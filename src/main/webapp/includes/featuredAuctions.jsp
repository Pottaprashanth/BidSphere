<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<section class="featured-section py-5" id="auctions">

    <div class="container">

        <h2 class="text-center mb-5">
            Featured Auctions
        </h2>

        <div class="row g-4">

            <div class="col-12 col-md-6 col-lg-4">

                <div class="card auction-card h-100">

                    <img src="${pageContext.request.contextPath}/images/iphone_18.png"
                         class="card-img-top product-image"
                         alt="Apple iPhone 18 Pro">

                    <div class="card-body">

                        <div class="d-flex justify-content-between
                                    align-items-center mb-3">

                            <span class="text-secondary">
                                Electronics
                            </span>

                            <span class="live-badge">
                                ● LIVE
                            </span>

                        </div>

                        <h5 class="card-title">
                            Apple iPhone 18 Pro
                        </h5>

                        <p class="text-secondary mb-1 mt-3">
                            Current Bid
                        </p>

                        <h3 class="bid-price">
                            ₹45,000
                        </h3>

                        <div class="d-flex justify-content-between mt-3">

                            <span>24 Bids</span>

                            <span>02h 30m left</span>

                        </div>

                    </div>

                    <div class="card-footer bg-white border-0 p-3">

                        <button class="btn bid-btn w-100" disabled>
                            Place Bid
                        </button>

                    </div>

                </div>

            </div>

        </div>

    </div>

</section>