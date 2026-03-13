import axios from "axios";
import React, { useEffect, useState } from "react";
import { Carousel, Accordion, Button, Container, Row, Col , Modal} from "react-bootstrap";
import { API_BASE } from "../services/inventoryService";
import { useEffectEvent } from "react";

function NewsAndFaq() {
const [data, setData] = useState("");
 const [faqs, setFaqs] = useState([]); // all FAQs
 const [showModal, setShowModal] = useState(false); // modal state

const api = async () => {
  try {
    const response = await axios.get(`${API_BASE}/home/homeDetails`);
    setData(response.data);
    
  } catch (error) {
    console.error(error);
  }
   
}

const fetchFaqs = async () => {
    try {
      const response = await axios.get(`${API_BASE}/home/faqsall`);
      // Filter active FAQs and sort by id DESC
      const activeFaqs = response.data
        .filter(faq => faq.isActive)
        .sort((a, b) => b.id - a.id);
      setFaqs(activeFaqs);
    } catch (error) {
      console.error("Error fetching FAQs:", error);
    }
  };

useEffect(() => {
 api();
 fetchFaqs();
}, [])

  // latest 5 FAQs for main page
  const latestFaqs = faqs.slice(0, 5);

  return (
    <>
      {/* ===== Latest News Section ===== */}
   <Container
  className="my-5 stats-container"
  style={{
    borderRadius: "18px",
    padding: "50px 25px",
  }}
>
  <Row className="text-center align-items-center">
    {/* 1 - Unique Products */}
    <Col md={3} sm={6} className="mb-4">
      <div className="stat-box enhanced-stat">
        <div className="stat-icon-wrapper enhanced-icon">
          <img
            src={`${process.env.REACT_APP_IMAGE_BASE_URL}/icons/shoppingbag.png`}
            alt="Unique Products"
            className="stat-icon"
          />
        </div>
        <p className="stat-title">No. of unique products</p>
        <h3 className="stat-value">{data.uniqueProduct}</h3>
      </div>
    </Col>

    {/* 2 - Total Products */}
    <Col md={3} sm={6} className="mb-4">
      <div className="stat-box enhanced-stat">
        <div className="stat-icon-wrapper enhanced-icon">
          <img
            src={`${process.env.REACT_APP_IMAGE_BASE_URL}/icons/shoppingbag.png`}
            alt="Total Products"
            className="stat-icon"
          />
        </div>
        <p className="stat-title">Total products</p>
        <h3 className="stat-value">{data.totalProduct}</h3>
      </div>
    </Col>

    {/* 3 - Registered Buyers */}
    <Col md={3} sm={6} className="mb-4">
      <div className="stat-box enhanced-stat">
        <div className="stat-icon-wrapper enhanced-icon">
          <img
            src={`${process.env.REACT_APP_IMAGE_BASE_URL}/icons/user.png`}
            alt="Registered Buyers"
            className="stat-icon"
          />
        </div>
        <p className="stat-title">No. of Registered Buyers</p>
        <h3 className="stat-value">{data.registeredUser}</h3>
      </div>
    </Col>

    {/* 4 - Purchase Requests */}
    <Col md={3} sm={6} className="mb-4">
      <div className="stat-box enhanced-stat">
        <div className="stat-icon-wrapper enhanced-icon">
          <img
            src={`${process.env.REACT_APP_IMAGE_BASE_URL}/icons/cartbag.png`}
            alt="Purchase Request"
            className="stat-icon"
          />
        </div>
        <p className="stat-title">No. of Products Delivered</p>
        <h3 className="stat-value">{data.productsDelivered}</h3>
      </div>
    </Col>
  </Row>
</Container>


      {/* ===== FAQ Section ===== */}
      <Container className="my-5">
         <div className="d-flex justify-content-between align-items-center">
          <h2 className="faq-title">HAVE ANY QUESTIONS?</h2>
          <Button className="view-all-btn" onClick={() => setShowModal(true)}>
            View all FAQs
          </Button>
        </div>

        <Accordion defaultActiveKey="0" id="faqAccordion" className="mt-3">
          {latestFaqs.map((faq, index) => (
            <Accordion.Item eventKey={index.toString()} key={faq.id}>
              <Accordion.Header>{faq.questionEn}</Accordion.Header>
              <Accordion.Body>{faq.answerEn}</Accordion.Body>
            </Accordion.Item>
          ))}
        </Accordion>
      </Container>

       {/* ===== Modal for all FAQs ===== */}
      <Modal
        show={showModal}
        onHide={() => setShowModal(false)}
        size="lg"
        centered
      >
        <Modal.Header closeButton>
          <Modal.Title>All FAQs</Modal.Title>
        </Modal.Header>
        <Modal.Body
          style={{
            maxHeight: "70vh", // limit height
            overflowY: "auto",  // vertical scroll
          }}
        >
          <Accordion defaultActiveKey="0">
            {faqs.map((faq, index) => (
              <Accordion.Item eventKey={index.toString()} key={faq.id}>
                <Accordion.Header>{faq.questionEn}</Accordion.Header>
                <Accordion.Body>{faq.answerEn}</Accordion.Body>
              </Accordion.Item>
            ))}
          </Accordion>
        </Modal.Body>
      </Modal>

    </>
  );
}

export default NewsAndFaq;
