package com.bidsphere.listener;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import com.bidsphere.dao.AuctionDao;
import com.bidsphere.daoimpl.AuctionDaoImpl;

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
