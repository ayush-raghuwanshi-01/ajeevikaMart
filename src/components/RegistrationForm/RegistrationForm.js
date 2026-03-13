import React, { useState } from "react";
import { Container, Form, Button, Spinner, Row, Col } from "react-bootstrap";
import RegistrationAccess from "./RegistrationAccess";
import MobileDetails from "./MobileDetails";
import PrimaryDetails from "./PrimaryDetails";
import BankDetails from "./BankDetails";
import MemberDetails from "./MemberDetails";
import { toast } from "react-toastify";
import { useNavigate } from "react-router-dom";
import Swal from "sweetalert2";

const RegistrationForm = () => {
  const [verified, setVerified] = useState(false);
  const [shgData, setShgData] = useState(null);
  const [loading, setLoading] = useState(false);

  //  user-editable states
  const [newMobileNumber, setNewMobileNumber] = useState("");
  const [shgOwnerName, setShgOwnerName] = useState("");
  const [shgOwnerDesignation, setShgOwnerDesignation] = useState("");
  const [whatsappMobile, setWhatsappMobile] = useState(""); // optional WhatsApp/mobile number, will set as main mobile no in db

  const handleVerified = () => setVerified(true);

  //  When data is fetched, also prefill manual fields if available
  const handleShgFetched = (data) => {
    console.log("data from register::", data);
    setShgData(data);
    setNewMobileNumber(data.newMobileNo || "");
    setShgOwnerName(data?.srlm?.shgOwnerName || "");
    setShgOwnerDesignation(data?.srlm?.shgOwnerDesignation || "");
    setWhatsappMobile(data.mobileNo || ""); // fill optional WhatsApp number if available
  };

  //  Reset everything after successful submission
  const resetForm = () => {
    setVerified(false);
    setShgData(null);
    setNewMobileNumber("");
    setShgOwnerName("");
    setShgOwnerDesignation("");
    setWhatsappMobile("");
  };

  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!shgOwnerName.trim()) {
      toast.warn(" Please enter Group Owner Name");
      return;
    }

    if (!shgOwnerDesignation.trim()) {
      toast.warn(" Please enter Designation");
      return;
    }

    if (!shgData?.srlm) {
      toast.warn(" SHG data not available");
      return;
    }
    
    const confirmMessage = "Are you sure you want to submit?";
    const result = await Swal.fire({
      title: "Confirm",
      text: confirmMessage,
      icon: "question",
      showCancelButton: true,
      confirmButtonText: "Yes",
      cancelButtonText: "Cancel",
      confirmButtonColor: "#ff4081",
      cancelButtonColor: "#7f7e7e",
    });

    //  retain DB value if user field left blank
    const payload = {
      srlm: {
        id: shgData?.srlm?.id || "",
        shgGroupCode: shgData?.srlm?.shgGroupCode || "",
        groupName: shgData?.srlm?.groupName || "",
        groupFormationDate: shgData?.srlm?.groupFormationDate || "",
        strgroupFormationDate: shgData?.srlm?.strgroupFormationDate || "",
        srlmBankDetailsBean: {
          bankName: shgData?.srlm?.srlmBankDetailsBean?.bankName || "",
          branchName: shgData?.srlm?.srlmBankDetailsBean?.branchName || "",
          ifscCode: shgData?.srlm?.srlmBankDetailsBean?.ifscCode || "",
          //bankAccountNo: shgData?.srlm?.srlmBankDetailsBean?.bankAccountNo || "",
        },
        location: {
          state: {
            demoGraphyNameEnglish:
              shgData?.srlm?.location?.state?.demoGraphyNameEnglish ||
              "Madhya Pradesh",
          },
          district: {
            demoGraphyNameEnglish:
              shgData?.srlm?.location?.district?.demoGraphyNameEnglish || "",
          },
          block: {
            demoGraphyNameEnglish:
              shgData?.srlm?.location?.block?.demoGraphyNameEnglish || "",
          },
        },
        listSrlmSHGMember:
          shgData?.srlm?.listSrlmSHGMember?.map((member) => ({
            shgMemberCode: member?.shgMemberCode || "",
            memberName: member?.memberName || "",
            //address: member?.address || "—",
            //mobile: member?.mobile || "—",
            // gender:member?.gender||""
          })) || [],
        subDepartmentBean: {
          subDepartmentNameEnglish:
            shgData?.srlm?.subDepartmentBean?.subDepartmentNameEnglish ||
            "Madhya Pradesh State Rural Livelihood Mission (MPSRLM)",
          department: {
            departmentNameEnglish:
              shgData?.srlm?.subDepartmentBean?.department
                ?.departmentNameEnglish ||
              "Department of Panchayat and Rural Development",
          },
        },
      },

      //  root-level editable fields
      shgCode: shgData?.srlm?.shgGroupCode || "",
      mobileNo: shgData?.srlm?.mobileNo || whatsappMobile.trim() || "",
      newMobileNo: newMobileNumber?.trim(),
      shgOwnerName: shgOwnerName?.trim() || shgData?.srlm?.shgOwnerName || "",
      shgOwnerDesignation:
        shgOwnerDesignation?.trim() || shgData?.srlm?.shgOwnerDesignation || "",
    };

    try {
      setLoading(true);
      const response = await fetch(
        `${process.env.REACT_APP_API_URL}/mpmartv/RegisterSHG`,
        {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify(payload),
        },
      );

      const result = await response.json();

      //   if (response.ok) {
      //     toast.success("🎉Registration successful!");
      //     resetForm();
      //     setTimeout(() => {
      //       navigate("/login");
      //     }, 2000);
      //   } else {
      //     toast.error("❌ error occurred: " + (result.message || "unknown error"));
      //   }
      // } catch (error) {
      //   console.error("❌ API Error:", error);
      //   toast.error("🚫 There was an error connecting to the server!");
      // } finally {
      //   setLoading(false);
      // }
      const groupCode = payload.shgCode;
      // SUCCESS CASE
      if (response.ok && result.successMessage) {
        toast.success(result.successMessage);
        resetForm();
        setTimeout(() => navigate("/login"), 2000);
      }
      // ERROR CASE
      else if (result.errorMessage) {
        let errorText = result.errorMessage;

        if (errorText.toLowerCase().includes("already registered")) {
          errorText = `SHG with Group Code ${groupCode} already registered!`;
          setTimeout(() => navigate("/usertypeselection"), 3000);
        }

        toast.error(errorText);
      }

      //  FALLBACK (unexpected response)
      else {
        toast.error("Unknown error occurred!");
      }
    } catch (error) {
      console.error("API Error:", error);
      toast.error(" Server connection error!");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="form-bg py-4">
      <Container>
        <div className="form-card p-4 shadow-sm bg-white rounded">
          <h4 className="text-center text-primary fw-bold mb-4">
            Self Help Group Registration
          </h4>

          {/* Step 1: SHG verification */}
          <RegistrationAccess
            onVerified={handleVerified}
            onShgFetched={handleShgFetched}
          />

          {/* Step 2: Full Form */}
          {verified && (
            <Form onSubmit={handleSubmit}>
              {/* 🔹 user-editable section */}
              <Row className="g-3">
                <Col md={6} style={{ display: "none" }}>
                  <Form.Group className="mb-3">
                    <Form.Label>New Mobile Number</Form.Label>
                    <Form.Control
                      type="text"
                      value={newMobileNumber}
                      onChange={(e) => setNewMobileNumber(e.target.value)}
                      placeholder="Please enter the Mobile Number"
                    />
                  </Form.Group>
                </Col>
                <Col md={6}>
                  {/* <Form.Group className="mb-3">
                <Form.Label>समूह स्वामी का नाम</Form.Label>
                <Form.Control
                  type="text"
                  value={shgOwnerName}
                  onChange={(e) => setShgOwnerName(e.target.value)}
                  placeholder="नाम दर्ज करें"
                />
              </Form.Group> */}
                  <Form.Group className="mb-3">
                    <Form.Label>
                      Group Owner Name <span className="text-danger">*</span>
                    </Form.Label>
                    <Form.Control
                      type="text"
                      value={shgOwnerName}
                      required
                      onChange={(e) => {
                        const value = e.target.value;
                        const regex = /^[A-Za-z\u0900-\u097F ]*$/;

                        if (regex.test(value)) {
                          setShgOwnerName(value);
                        }
                      }}
                      placeholder="enter name"
                    />
                  </Form.Group>
                </Col>
                <Col md={6}>
                  {/* <Form.Group className="mb-4">
                <Form.Label>पदनाम</Form.Label>
                <Form.Control
                  type="text"
                  value={shgOwnerDesignation}
                  onChange={(e) => setShgOwnerDesignation(e.target.value)}
                  placeholder="पदनाम दर्ज करें"
                />
              </Form.Group> */}
                  <Form.Group className="mb-4">
                    <Form.Label>
                      Designation <span className="text-danger">*</span>
                    </Form.Label>
                    <Form.Control
                      type="text"
                      value={shgOwnerDesignation}
                      required
                      onChange={(e) => {
                        const value = e.target.value;
                        // Allow only Hindi + English alphabets + spaces
                        const regex = /^[A-Za-z\u0900-\u097F ]*$/;
                        if (regex.test(value)) {
                          setShgOwnerDesignation(value);
                        }
                      }}
                      placeholder="Enter Designation"
                    />
                  </Form.Group>
                </Col>
              </Row>
              {/* 🔹 read-only details */}
              {/* <PrimaryDetails shgData={shgData} /> */}
              <PrimaryDetails
                shgData={shgData}
                whatsappMobile={whatsappMobile}
                setWhatsappMobile={setWhatsappMobile} // must be passed
              />
              <BankDetails shgData={shgData} />
              <MemberDetails shgData={shgData} />

              {/*  Submit Button */}
              <div className="text-center mt-4">
                <Button
                  type="submit"
                  variant="success"
                  disabled={loading}
                  className="px-4 me-3"
                >
                  {loading ? (
                    <>
                      <Spinner animation="border" size="sm" className="me-2" />
                      Submitting .....
                    </>
                  ) : (
                    "Submit"
                  )}
                </Button>

                <Button
                  type="button"
                  variant="secondary"
                  //onClick={resetForm}
                  onClick={() => {
                    resetForm();
                    navigate("/shgregister", { state: { reset: true } });
                  }}
                  disabled={loading}
                >
                  Reset
                </Button>
              </div>
            </Form>
          )}
        </div>
      </Container>
    </div>
  );
};

export default RegistrationForm;
