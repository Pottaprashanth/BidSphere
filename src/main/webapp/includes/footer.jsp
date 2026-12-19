<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.time.Year" %>

<footer class="footer-section pt-5 pb-3">

    <div class="container">

        <div class="row g-4">

            <!-- Company Information -->

            <div class="col-12 col-md-6 col-lg-4">

                <h2 class="logo">
                    Bid<span>Sphere</span>
                </h2>

                <p class="footer-description mt-3">
                    Discover unique products, participate
                    in online auctions and win your
                    favourite items.
                </p>

            </div>

            <!-- Quick Links -->

            <div class="col-12 col-md-6 col-lg-2">

                <h5>Quick Links</h5>

                <ul class="list-unstyled footer-links">

                    <li>
                        <a href="${pageContext.request.contextPath}/index.jsp">
                            Home
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}/index.jsp#auctions">
                            Auctions
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}/index.jsp#categories">
                            Categories
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}/index.jsp#how-it-works">
                            How It Works
                        </a>
                    </li>

                </ul>

            </div>

            <!-- Categories -->

            <div class="col-12 col-md-6 col-lg-3">

                <h5>Categories</h5>

                <ul class="list-unstyled footer-links">

                    <li>Electronics</li>
                    <li>Vehicles</li>
                    <li>Fashion</li>
                    <li>Books</li>

                </ul>

            </div>

            <!-- Contact Information -->

            <div class="col-12 col-md-6 col-lg-3">

                <h5>Contact Us</h5>

                <p>Hyderabad, Telangana</p>

                <p>India</p>

                <p>support@bidsphere.example</p>

            </div>

        </div>

        <hr class="footer-line">

        <div class="text-center">

            <p class="mb-0">

                &copy; <%= Year.now().getValue() %>
                BidSphere. All Rights Reserved.

            </p>

        </div>

    </div>

</footer>