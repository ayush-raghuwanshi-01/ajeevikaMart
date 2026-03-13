import React from "react";
import Layout from "../layout/Layout";
import HeroSection from "../components/HeroSection";
import CategorySection from "../components/CategorySection";
import TrendingProducts from "../components/TrendingProducts";
import LocationProducts from "../components/LocationProducts"
import NewsAndFaq from "../components/NewsAndFaq";
// import AdvanceSearch from "../components/AdvanceSearch";

function Home() {
  return (
    <>
      <HeroSection />
      {/* <AdvanceSearch /> */}
      <CategorySection />
      <TrendingProducts />
      <LocationProducts />
      <NewsAndFaq />
  
    </>
  );
}

export default Home;
