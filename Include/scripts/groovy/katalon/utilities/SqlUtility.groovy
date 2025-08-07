package katalon.utilities

import org.apache.commons.text.StringEscapeUtils

import net.sf.jsqlparser.parser.CCJSqlParserUtil
import net.sf.jsqlparser.statement.Statement

class SqlUtility {
	public static void compareSchemas(String query1, String query2) {
		String unescapedQuery1 = StringEscapeUtils.unescapeJava(query1)
		String unescapedQuery2 = StringEscapeUtils.unescapeJava(query2)

		Statement stmt1 = CCJSqlParserUtil.parse(unescapedQuery1)
		Statement stmt2 = CCJSqlParserUtil.parse(unescapedQuery2)

		String parsedSql1 = stmt1.toString();
		String parsedSql2 = stmt2.toString();

		parsedSql1.equals(parsedSql2);
	}
}