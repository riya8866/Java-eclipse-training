<%@ taglib uri="http://java.sun.com/jsp/jstl/sql" prefix="sql" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>  
<html>  
<body>  
   
<sql:setDataSource var="ds" driver="com.mysql.jdbc.Driver"  
     url="jdbc:mysql://@localhost:3306/trainings"  
     user="root"  password="riya123"/>  
  
<sql:query dataSource="${ds}" var="rs">  
SELECT * from employee;  
</sql:query>  
   
<table border="2" width="60%" align="center">
<caption>Employee Information</caption>  
<tr>  
<th>No</th>  
<th>Name</th>  
<th>Sal</th>  
 
</tr>  
<c:forEach var="resultSet" items="${rs.rows}">  
<tr>  
<td><c:out value="${resultSet.EmpNo}"/></td>  
<td><c:out value="${resultSet.EmpName}"/></td>  
<td><c:out value="${resultSet.EmpSal}"/></td>  
</tr>  
</c:forEach>  
</table>  
  
</body>  
</html>