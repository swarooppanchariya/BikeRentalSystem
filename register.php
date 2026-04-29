<?php
$conn = new mysqli("localhost", "root", "", "bike_rental_system");

if ($conn->connect_error) {
    die("Connection failed: " . $conn->connect_error);
}

$name = $_POST['name'] ?? '';
$email = $_POST['email'] ?? '';
$password = $_POST['password'] ?? '';

if ($name == '' || $email == '' || $password == '') {
    echo "Missing data";
    exit;
}

$sql = "INSERT INTO users (name, email, password, role) VALUES ('$name', '$email', '$password', 'user')";

if ($conn->query($sql) === TRUE) {
    echo "SUCCESS";
} else {
    echo "ERROR";
}
?>