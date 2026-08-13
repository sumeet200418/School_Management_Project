import { useState } from "react";
import { useNavigate, useParams } from "react-router-dom";

import { uploadStudentPhoto } from "../../services/fileUploadService";

function StudentPhotoUpload() {

    const { id } = useParams();

    const navigate = useNavigate();

    const [file, setFile] = useState(null);

    const [loading, setLoading] = useState(false);

    const [error, setError] = useState("");

    const [success, setSuccess] = useState("");


    const handleFileChange = (event) => {

        const selectedFile = event.target.files[0];

        setFile(selectedFile);

        setError("");

        setSuccess("");
    };


    const handleSubmit = async (event) => {

        event.preventDefault();

        if (!file) {

            setError("Please select a photo.");

            return;
        }

        try {

            setLoading(true);

            setError("");

            setSuccess("");

            const response = await uploadStudentPhoto(
                id,
                file
            );

            console.log(
                "Upload response:",
                response.data
            );

            setSuccess(
                "Student photo uploaded successfully."
            );

            setTimeout(() => {

                navigate("/students");

            }, 1000);

        } catch (error) {

            console.error(
                "Photo upload error:",
                error
            );

            setError(
                error.response?.data?.message ||
                error.response?.data ||
                "Failed to upload student photo."
            );

        } finally {

            setLoading(false);

        }
    };


    return (

        <div>

            <div className="page-heading">

                <div>

                    <h2>
                        Upload Student Photo
                    </h2>

                    <p className="text-muted">
                        Student ID: {id}
                    </p>

                </div>

            </div>


            {success && (

                <div className="alert alert-success">

                    {success}

                </div>

            )}


            {error && (

                <div className="alert alert-danger">

                    {error}

                </div>

            )}


            <div className="card border-0 shadow-sm">

                <div className="card-body">

                    <form onSubmit={handleSubmit}>

                        <div className="mb-3">

                            <label className="form-label">

                                Select Student Photo

                            </label>

                            <input
                                type="file"
                                className="form-control"
                                accept="image/*"
                                onChange={handleFileChange}
                            />

                        </div>


                        {file && (

                            <div className="mb-3">

                                <p className="text-muted">

                                    Selected file:
                                    {" "}
                                    {file.name}

                                </p>

                                <img
                                    src={URL.createObjectURL(file)}
                                    alt="Student preview"
                                    style={{
                                        width: "150px",
                                        height: "150px",
                                        objectFit: "cover",
                                        borderRadius: "8px"
                                    }}
                                />

                            </div>

                        )}


                        <button
                            type="submit"
                            className="btn btn-primary me-2"
                            disabled={loading}
                        >

                            {loading
                                ? "Uploading..."
                                : "Upload Photo"}

                        </button>


                        <button
                            type="button"
                            className="btn btn-secondary"
                            onClick={() =>
                                navigate("/students")
                            }
                            disabled={loading}
                        >

                            Cancel

                        </button>

                    </form>

                </div>

            </div>

        </div>

    );
}

export default StudentPhotoUpload;