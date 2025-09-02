<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>게시판 글 수정</title>
</head>
<body>
	<h2>글 내용</h2>
	<hr>
	<form action="content_modifyOk">
		제 목 : <input type="text" name="btitle" size="50"><br><br>
		내 용 : <textarea rows="10" cols="45" name="bcontent"></textarea><br><br>
		글쓴이 : <input type="text" value="${boardDto.bname }"><br><br>
		글 등록일 : ${boardDto.bdate }<br><br>
		<input type="submit" value="글수정">
		<input type="button" value="취소" onclick="javascript:history.go(-1)">
		
	</form>
</body>
</html>