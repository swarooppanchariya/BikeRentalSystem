<?php
$conn = new mysqli("localhost", "root", "", "bike_rental_system");

if ($conn->connect_error) {
    die("Connection failed: " . $conn->connect_error);
}
?>