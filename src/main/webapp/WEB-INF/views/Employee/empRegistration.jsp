<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h2>Welcome to Employee Registration</h2>
	<form action="empRegistration.jsp">
		<table>
			<tr>
				<td>Name :</td>
				<td><input type="text" name="empname"></td>
			<tr/>
			<tr>
				<td>Email-Id :</td>
				<td><input type="email" name="empemail"></td>
			</tr>
			<tr>
				<td>Phone No :</td>
				<td><input type="number" name="empnumber"></td>
			</tr>

			<tr>
				<td>Department</td>
				<td><select name="Department">
						<option value="">----Select----</option>
						<option value="it">Information Technology</option>
						<option value="nif">Network & Infrastructure</option>
						<option value="sd">Software Development</option>

				</select></td>
			</tr>


		</table>
	</form>

</body>
</html>