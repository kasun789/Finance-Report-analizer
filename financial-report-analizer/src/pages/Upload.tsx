import { useState, useEffect } from 'react'

function Upload() {
  const [file, setFile] = useState<File | null>(null);
  const [isUploaded, setIsUploaded] = useState<boolean>(false);
  const [uploadMessage, setUploadMessage] = useState<string>('');
  const [isSuccess, setIsSuccess] = useState<boolean>(false);

  // Automatically hide toast after 3 seconds
  useEffect(() => {
    if (isUploaded) {
      const timer = setTimeout(() => {
        setIsUploaded(false);
      }, 3000);
      return () => clearTimeout(timer);
    }
  }, [isUploaded]);

  const handleSubmit = async (e : React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();

    if (!file) {
      alert('Please select a file first.');
      return;
    }

    const formData = new FormData();
    formData.append('file', file);

    try {
      const response = await fetch('http://localhost:8081/report/upload', {
        method: 'POST',
        body: formData,
      });

      if (response.ok) {
        setIsSuccess(true);
        setUploadMessage('File uploaded successfully!');
      } else {
        setIsSuccess(false);
        setUploadMessage(response.statusText);
      }
      setIsUploaded(true);
  } catch (error) {
      setIsUploaded(true);
      setIsSuccess(false);
      setUploadMessage('Error uploading file: ' + error);
      console.error('Error uploading file:', error);
    }
  }

  
  return (
    <>
      <div className="d-flex justify-content-center align-items-center vh-100">
        <form 
          onSubmit={handleSubmit} 
          className="d-flex flex-column align-items-center p-4 bg-light rounded shadow" 
          style={{ width: "800px" }}>

        <label htmlFor="fileUpload" className="form-label fw-bold text-center">
          Upload Financial Report
        </label>

        <input 
          type="file" 
          id="fileUpload"
          className="form-control mb-3"
          onChange={(e) => setFile(e.target.files?.[0] ?? null)}
        />

        {file && <p className="mt-2 text-muted text-center">Selected file: {file.name}</p>}
          <button type="submit" className="btn btn-primary w-100">
            <i className="bi bi-upload me-2"></i> Upload
          </button>
        </form>
      </div>

      {isUploaded && (
        <div className={`toast show position-fixed bottom-0 end-0 m-3 text-white ${isSuccess ? 'bg-success' : 'bg-danger'}`} 
          role="alert" 
          aria-live="assertive" 
          aria-atomic="true"
        >
          <div className="toast-header text white">
            <strong className="me-auto">{isSuccess ? 'Success' : 'Error'}</strong>
            <button 
              type='button'
              className='btn-close btn-close-white'
              aria-label='Close'
            ></button>
          </div>

          <div className="toast-body">
            {uploadMessage}
          </div>
        </div>
      )}
      
    </>
  )
}

export default Upload
