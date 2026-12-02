
<!DOCTYPE html>
<html>
<head>
    <title>Student Marks Calculator</title>
    <link rel="stylesheet" href="style.css">
</head>

<body>

<div class="container">

    <h1>Student Marks Calculator</h1>

    <form action="calculate" method="post">

        <label>Student Name:</label>
        <input type="text" name="name" required>

        <label>DBMS:</label>
        <input type="number" name="m1" min="0" max="100" required>

        <label>Data Structures:</label>
        <input type="number" name="m2" min="0" max="100" required>

        <label>Operating Systems:</label>
        <input type="number" name="m3" min="0" max="100" required>

        <button type="submit">Calculate Result</button>

    </form>

</div>

</body>
</html>
