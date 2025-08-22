<jsp:useBean id="user" class="com.trainings.mvc.model.User" />
<jsp:useBean id="userDao" class="com.trainings.mvc.dao.UserDaoImpl" />

<jsp:setProperty name="user" property="*" />

<%
    // Validate user and determine target page
    String res = userDao.validate(user)+ ".jsp"; 

%>

<jsp:forward page="<%=res%>">
    <jsp:param name="un" value="<%=user.getUserName()%>" />
</jsp:forward>
