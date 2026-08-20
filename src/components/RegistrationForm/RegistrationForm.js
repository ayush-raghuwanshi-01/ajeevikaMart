import React, { useState } from "react";
import { Form, Button, Row, Col } from "react-bootstrap";
import RegistrationAccess from "./RegistrationAccess";
import PrimaryDetails from "./PrimaryDetails";
import BankDetails from "./BankDetails";
import MemberDetails from "./MemberDetails";
import { toast } from "react-toastify";
import { useNavigate } from "react-router-dom";
import Swal from "sweetalert2";
import {
  normalizeGstin,
  normalizePan,
  validateGstAndPanOptional,
} from "./shgTaxValidation";

const RegistrationForm = () => {
  const [verified, setVerified] = useState(false);
  const [shgData, setShgData] = useState(null);
  const [loading, setLoading] = useState(false);

  const [newMobileNumber, setNewMobileNumber] = useState("");
  const [shgOwnerName, setShgOwnerName] = useState("");
  const [shgOwnerDesignation, setShgOwnerDesignation] = useState("");
  const [whatsappMobile, setWhatsappMobile] = useState("");
  const [gstNo, setGstNo] = useState("");
  const [panNo, setPanNo] = useState("");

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
    setGstNo("");
    setPanNo("");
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

    const gstPanError = validateGstAndPanOptional(gstNo, panNo);
    if (gstPanError) {
      newErrors.gstPan = gstPanError;
    }

    setErrors(newErrors);

    // ❗ focus first invalid field
    if (newErrors.shgOwnerName) {
      document.getElementById("shgOwnerName")?.focus();
    } else if (newErrors.shgOwnerDesignation) {
      document.getElementById("shgOwnerDesignation")?.focus();
    } else if (newErrors.gstPan) {
      document.getElementById("gstNo")?.focus();
    }

    return Object.keys(newErrors).length === 0;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!validateForm()) {
      const gstPanMsg = validateGstAndPanOptional(gstNo, panNo);
      toast.warn(gstPanMsg || "Please fill all required fields");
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
      gstNo: normalizeGstin(gstNo) || null,
      panNo: normalizePan(panNo) || null,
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

  const IMAGE_URL = process.env.REACT_APP_IMAGE_BASE_URL;

  return (
    <div
      className="rf-wrapper"
      style={{ backgroundImage: `url(${IMAGE_URL}/images/Signpubg.png)` }}
    >
      {/* Warm overlay */}
      <div className="rf-bg-overlay" aria-hidden="true" />

      {/* Centered form panel */}
      <div className="rf-form-panel">
        <div className="rf-form-card">
          {/* Logo on card */}
          <img
            src={`${IMAGE_URL}/images/aajeevika_logo_blue.png`}
            alt="Aajeevika Mart"
            className="rf-card-logo"
            onClick={() => navigate("/")}
          />
          <h4 className="rf-card-title">SHG Registration</h4>
          <p className="rf-card-subtitle">Self Help Group Seller Registration</p>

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

              <Row className="g-3 mt-1">
                <Col md={6}>
                  <Form.Group>
                    <Form.Label>GSTIN Number</Form.Label>
                    <Form.Control
                      id="gstNo"
                      type="text"
                      maxLength={15}
                      placeholder="15-character GSTIN (optional)"
                      value={gstNo}
                      isInvalid={!!errors.gstPan && !!normalizeGstin(gstNo)}
                      onChange={(e) => {
                        const value = e.target.value
                          .toUpperCase()
                          .replace(/[^0-9A-Z]/g, "");
                        setGstNo(value.slice(0, 15));
                        setErrors((p) => ({ ...p, gstPan: "" }));
                      }}
                    />
                    <Form.Text muted>Optional. Valid 15-character GSTIN format.</Form.Text>
                  </Form.Group>
                </Col>

                <Col md={6}>
                  <Form.Group>
                    <Form.Label>PAN Number</Form.Label>
                    <Form.Control
                      id="panNo"
                      type="text"
                      maxLength={10}
                      placeholder="10-character PAN (optional)"
                      value={panNo}
                      isInvalid={!!errors.gstPan && !!normalizePan(panNo)}
                      onChange={(e) => {
                        const value = e.target.value
                          .toUpperCase()
                          .replace(/[^0-9A-Z]/g, "");
                        setPanNo(value.slice(0, 10));
                        setErrors((p) => ({ ...p, gstPan: "" }));
                      }}
                    />
                    <Form.Text muted>Optional. 5 letters, 4 digits, 1 letter.</Form.Text>
                  </Form.Group>
                </Col>
              </Row>

              {errors.gstPan && (
                <div className="text-danger small mt-1">{errors.gstPan}</div>
              )}

              <PrimaryDetails
                shgData={shgData}
                whatsappMobile={whatsappMobile}
                setWhatsappMobile={setWhatsappMobile}
              />
              <BankDetails shgData={shgData} />
              <MemberDetails shgData={shgData} />

              <div className="text-center mt-4">
                <Button type="submit" disabled={loading} className="rf-submit-btn">
                  {loading ? "Submitting..." : "Submit Registration"}
                </Button>
              </div>
            </Form>
          )}
        </div>
        <p className="rf-login-text">
          Already registered?{" "}
          <button className="rf-login-link" onClick={() => navigate("/login")}>
            Sign in here
          </button>
        </p>
      </div>
    </div>
  );
};

export default RegistrationForm;