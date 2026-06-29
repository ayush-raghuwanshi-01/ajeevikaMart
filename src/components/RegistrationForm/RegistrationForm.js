import React, { useState } from "react";
import { Container, Form, Button, Spinner, Row, Col } from "react-bootstrap";
import RegistrationAccess from "./RegistrationAccess";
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

  const [newMobileNumber, setNewMobileNumber] = useState("");
  const [shgOwnerName, setShgOwnerName] = useState("");
  const [shgOwnerDesignation, setShgOwnerDesignation] = useState("");
  const [whatsappMobile, setWhatsappMobile] = useState("");

  // ✅ ERROR STATE
  const [errors, setErrors] = useState({});

  const navigate = useNavigate();

  const handleVerified = () => setVerified(true);
  const [verifiedMobileNo, setVerifiedMobileNo] = useState("");

  const handleShgFetched = (data) => {
    setShgData(data);

   const verifiedMobile =
  data?.newMobileNumber ||
  data?.mobileNo ||
  "";

setNewMobileNumber(verifiedMobile);
setVerifiedMobileNo(verifiedMobile);
    setShgOwnerName(data?.srlm?.shgOwnerName || "");
    setShgOwnerDesignation(data?.srlm?.shgOwnerDesignation || "");
    setWhatsappMobile(data?.newMobileNumber || data?.srlm?.mobileNo || "");
  };

  const resetForm = () => {
    setVerified(false);
    setShgData(null);
    setNewMobileNumber("");
    setShgOwnerName("");
    setShgOwnerDesignation("");
    setWhatsappMobile("");
    setErrors({});
  };

  // ✅ VALIDATION FUNCTION
  const validateForm = () => {
    let newErrors = {};

    if (!shgOwnerName.trim()) {
      newErrors.shgOwnerName = "Group Owner Name is required";
    }

    if (!shgOwnerDesignation.trim()) {
      newErrors.shgOwnerDesignation = "Designation is required";
    }

    if (!shgData?.srlm) {
      newErrors.shgData = "SHG data not available";
    }

    setErrors(newErrors);

    // ❗ focus first invalid field
    if (newErrors.shgOwnerName) {
      document.getElementById("shgOwnerName")?.focus();
    } else if (newErrors.shgOwnerDesignation) {
      document.getElementById("shgOwnerDesignation")?.focus();
    }

    return Object.keys(newErrors).length === 0;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!validateForm()) {
      toast.warn("Please fill all required fields");
      return;
    }

    const result = await Swal.fire({
      title: "Confirm",
      text: "Are you sure you want to submit?",
      icon: "question",
      showCancelButton: true,
      confirmButtonText: "Yes",
      cancelButtonText: "Cancel",
      confirmButtonColor: "#ff4081",
      cancelButtonColor: "#7f7e7e",
    });

    if (!result.isConfirmed) return;

    const payload = {
      srlm: {
        shgGroupCode: shgData?.srlm?.shgGroupCode || "",
        groupName: shgData?.srlm?.groupName || "",
        groupFormationDate: shgData?.srlm?.groupFormationDate || "",
        strgroupFormationDate: shgData?.srlm?.strgroupFormationDate || "",
        srlmBankDetailsBean: {
          bankName: shgData?.srlm?.srlmBankDetailsBean?.bankName || "",
          branchName: shgData?.srlm?.srlmBankDetailsBean?.branchName || "",
          ifscCode: shgData?.srlm?.srlmBankDetailsBean?.ifscCode || "",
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
          shgData?.srlm?.listSrlmSHGMember?.map((m) => ({
            shgMemberCode: m?.shgMemberCode || "",
            memberName: m?.memberName || "",
          })) || [],
      },

      shgCode: shgData?.srlm?.shgGroupCode || "",
      // mobileNo: whatsappMobile?.trim() || shgData?.srlm?.mobileNo || "",
      // newMobileNumber: newMobileNumber?.trim(),
      // newMobileNo: newMobileNumber?.trim(),

    mobileNo: verifiedMobileNo?.trim(),

// Alternate / WhatsApp Number
newMobileNo: whatsappMobile?.trim(),

      shgOwnerName: shgOwnerName.trim(),
      shgOwnerDesignation: shgOwnerDesignation.trim(),
    };

    try {
      setLoading(true);

      const response = await fetch(
        `${process.env.REACT_APP_API_URL}/mpmartv/RegisterSHG`,
        {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify(payload),
        }
      );

      const apiResult = await response.json();

      if (response.ok && apiResult.successMessage) {
        toast.success(apiResult.successMessage);
        resetForm();
        setTimeout(() => navigate("/login"), 2000);
      } else {
        toast.error(apiResult.errorMessage || "Unknown error");
      }
    } catch (err) {
      toast.error("Server error");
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

          <RegistrationAccess
            onVerified={handleVerified}
            onShgFetched={handleShgFetched}
            setVerifiedMobileNo={setVerifiedMobileNo}
          />

          {verified && (
            <Form noValidate onSubmit={handleSubmit}>
              <Row className="g-3">
                <Col md={6}>
                  <Form.Group>
                    <Form.Label>
                      Group Owner Name <span className="text-danger">*</span>
                    </Form.Label>
                    <Form.Control
                      id="shgOwnerName"
                      value={shgOwnerName}
                      isInvalid={!!errors.shgOwnerName}
                      onChange={(e) => {
                        setShgOwnerName(e.target.value);
                        setErrors((p) => ({ ...p, shgOwnerName: "" }));
                      }}
                    />
                    <Form.Control.Feedback type="invalid">
                      {errors.shgOwnerName}
                    </Form.Control.Feedback>
                  </Form.Group>
                </Col>

                <Col md={6}>
                  <Form.Group>
                    <Form.Label>
                      Designation <span className="text-danger">*</span>
                    </Form.Label>
                    <Form.Control
                      id="shgOwnerDesignation"
                      value={shgOwnerDesignation}
                      isInvalid={!!errors.shgOwnerDesignation}
                      onChange={(e) => {
                        setShgOwnerDesignation(e.target.value);
                        setErrors((p) => ({
                          ...p,
                          shgOwnerDesignation: "",
                        }));
                      }}
                    />
                    <Form.Control.Feedback type="invalid">
                      {errors.shgOwnerDesignation}
                    </Form.Control.Feedback>
                  </Form.Group>
                </Col>
              </Row>

              <PrimaryDetails
                shgData={shgData}
                whatsappMobile={whatsappMobile}
                setWhatsappMobile={setWhatsappMobile}
              />
              <BankDetails shgData={shgData} />
              <MemberDetails shgData={shgData} />

              <div className="text-center mt-4">
                <Button type="submit" disabled={loading}>
                  {loading ? "Submitting..." : "Submit"}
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