<?php
$conn = new mysqli("localhost", "root", "", "bike_rental_system");

$email = $_POST['email'] ?? '';
$password = $_POST['password'] ?? '';

if ($email == '' || $password == '') {
    echo "Missing data";
    exit;
}

$sql = "SELECT * FROM users WHERE email='$email' AND password='$password'";
$res = $conn->query($sql);

if ($res->num_rows > 0) {
    $row = $res->fetch_assoc();
    echo "SUCCESS|" . $row['id'] . "|" . $row['role'];
} else {
    echo "FAIL";
}
?>