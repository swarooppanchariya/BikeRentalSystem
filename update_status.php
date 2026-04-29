<?php
$conn = new mysqli("localhost", "root", "", "bike_rental_system");

$id = $_POST['id'] ?? '';
$status = $_POST['status'] ?? '';

if ($id == '' || $status == '') {
    echo "Missing data";
    exit;
}

$sql = "UPDATE enquiries SET status='$status' WHERE id='$id'";

if ($conn->query($sql)) {
    echo "Status changed to " . $status;
} else {
    echo "Error: " . $conn->error;
}
?>