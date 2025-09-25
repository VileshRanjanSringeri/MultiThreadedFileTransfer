const express = require('express');
const app = express();
const PORT = 3000;

const multer = require('multer');
const path = require('path');
const fs = require('fs');
 
const UPLOAD_DIR = path.join(__dirname, 'uploads');
if (!fs.existsSync(UPLOAD_DIR)) fs.mkdirSync(UPLOAD_DIR);

const storage = multer.diskStorage({
  destination: (req, file, cb) => cb(null, UPLOAD_DIR),
  filename: (req, file, cb) => cb(null, Date.now() + '-' + file.originalname)
});

const upload = multer({ storage });

// Middleware to parse JSON
app.use(express.json());

// Test route
app.get('/', (req, res) => {
  res.send('MultiThreadedFileTransfer Web Server is running 🚀');
});
app.post('/upload', upload.single('file'), (req, res) => {
  if (!req.file) return res.status(400).json({ message: 'No file uploaded' });
  res.json({ message: 'File uploaded successfully!', file: req.file });
});


app.listen(PORT, () => {
  console.log(`Server running on http://localhost:${PORT}`);
});
