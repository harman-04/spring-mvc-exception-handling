<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
        <head> </head>
        <body>
            <form:form action="welcome" modelAttribute="student">
                <label>First name: </label>
                 <form:input path="firstName" />
                 <br> <br>

                 <label>Last name: <label>
                    <form:input path = "lastName" />
                    <br> <br>

                 <label>Roll No: </label>
                    <form:input path="rollNo"/>
                    <br> <br>
                 <input type="submit" value="Submit" />

            </form:form>
        </body>
   </html>