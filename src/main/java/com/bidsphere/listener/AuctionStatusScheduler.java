package com.bidsphere.listener;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import com.bidsphere.dao.AuctionDao;
import com.bidsphere.daoimpl.AuctionDaoImpl;
import com.bidsphere.service.AuctionWinnerService;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AuctionStatusScheduler
        implements ServletContextListener {

    private ScheduledExecutorService scheduler;

    @Override
    public void contextInitialized(ServletContextEvent event) {

        scheduler = Executors.newSingleThreadScheduledExecutor();

        scheduler.scheduleWithFixedDelay(() -> {

            try {
                AuctionDao auctionDao = new AuctionDaoImpl();

                int updated = auctionDao.updateAuctionStatuses();

AuctionWinnerService winnerService =
        new AuctionWinnerService();

List<Integer> endedAuctionIds =
        auctionDao.getEndedAuctionsWithoutWinners();

for (Integer auctionId : endedAuctionIds) {

    try {
        boolean declared =
                winnerService.declareWinner(auctionId);

        if (declared) {
            System.out.println(
                "Winner declared for auction: " + auctionId);
        }

    } catch (Exception e) {
        System.err.println(
            "Winner declaration failed for auction: "
            + auctionId);
        e.printStackTrace();
    }
}

                if (updated > 0) {
                    event.getServletContext().log(
                        "Auction statuses updated: " + updated);
                }

            } catch (Exception e) {
                event.getServletContext().log(
                    "Error updating auction statuses", e);
            }

        }, 0, 1, TimeUnit.MINUTES);
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {

        if (scheduler != null) {
            scheduler.shutdownNow();
        }
    }
}
