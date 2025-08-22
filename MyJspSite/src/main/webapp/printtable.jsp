<%
	Integer num = Integer.parseInt(request.getParameter("num1"));
	for(int i=1;i<=10;i++){
		out.println((num*i)+"<br>");
	}

%>

<a href ="index.jsp">Back</a>