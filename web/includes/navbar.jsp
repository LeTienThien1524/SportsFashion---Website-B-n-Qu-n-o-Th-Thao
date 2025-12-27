<%-- 
    Document   : navbar
    Created on : Oct 7, 2025, 6:18:23?PM
    Author     : Le Tien Thien
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>

<nav class="main-nav">
    <ul>
        <c:forEach items="${LIST_CATEGORIES_GLOBAL}" var="parentCat">
            <c:if test="${empty parentCat.maDMCha}">
                <li>
                    <%-- ===== SỬA 1: Link cha trỏ đến /category ===== --%>
                    <a href="<c:url value='/category?cid=${parentCat.maDM}' />">${parentCat.tenDM}</a>

                    <ul class="dropdown">
                        <c:forEach items="${LIST_CATEGORIES_GLOBAL}" var="childCat">
                            <c:if test="${childCat.maDMCha == parentCat.maDM}">
                                <li>
                                    <%-- Link con VẪN trỏ đến /product --%>
                                    <a href="<c:url value='/product?cid=${childCat.maDM}' />">${childCat.tenDM}</a>
                                </li>
                            </c:if>
                        </c:forEach>
                    </ul>
                </li>
            </c:if>
        </c:forEach>

        <li><a href="<c:url value='/uudai.jsp' />">ƯU ĐÃI</a></li>
        <li><a href="<c:url value='/gioithieu.jsp' />">GIỚI THIỆU</a></li>
    </ul>
</nav>