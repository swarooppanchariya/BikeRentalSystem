<?php
$conn = new mysqli("localhost", "root", "", "bike_rental_system");

if ($conn->connect_error) {
    die("Connection failed: " . $conn->connect_error);
}

$user_id = $_POST['user_id'] ?? '';
$bike_id = $_POST['bike_id'] ?? '';
$message = $_POST['message'] ?? '';

if ($user_id == '' || $bike_id == '' || $message == '') {
    echo "Missing data";
    exit;
}

$sql = "INSERT INTO enquiries (user_id, bike_id, message) VALUES ('$user_id', '$bike_id', '$message')";

if ($conn->query($sql) === TRUE) {
    echo "Enquiry submitted successfully";
} else {
    echo "Error: " . $conn->error;
}
?>