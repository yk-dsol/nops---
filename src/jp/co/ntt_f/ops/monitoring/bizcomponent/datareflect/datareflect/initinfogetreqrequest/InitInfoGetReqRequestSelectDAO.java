package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initinfogetreqrequest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.group.REUANoList;
import jp.co.ntt_f.ops.message.eis.node.InitInfoGetReqRequestBO;
import jp.co.ntt_f.ops.message.eis.node.items.IpAddress;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 初期情報取得要求依頼処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瓦葺 圭介
 */
public class InitInfoGetReqRequestSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitInfoGetReqRequestSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期情報所得要求依頼処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "InitInfoGetReqRequestSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public InitInfoGetReqRequestSelectDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     * @see jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO
     *              #createSql(jp.co.nttcom.raspberry.common.connection.IBusinessObject)
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append    (HINT + " ");
        sb.append    ("A.A_XFERUA_NO, ");
        sb.append    ("A.A_XFER_ID, ");
        sb.append    ("B.A_IP_ADDRESS ");
        sb.append("FROM E_XFER A, ");
        sb.append     ("E_CENTER_DIV B ");
        sb.append("WHERE A.A_XFER_ID = ? ");
        sb.append  ("AND A.A_GENYOU_FLG = ");
        sb.append        (GenyouFlgConstants.FLAG_ON).append(" ");
        sb.append  ("AND B.A_CENTER_DIV_ID = A.A_CENTER_DIV_ID ");
        sb.append  ("AND B.A_GENYOU_FLG = ");
        sb.append        (GenyouFlgConstants.FLAG_ON).append(" ");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO
     *              #setParameter(java.sql.PreparedStatement, jp.co.nttcom.raspberry.common.connection.IBusinessObject)
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        DataSakuseiBO paramBO = (DataSakuseiBO)bo;
        int i = 0;
        ps.setString(++i, paramBO.getDataSatblId());    // データ作成対象ID

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO
     *              #getResult(java.sql.ResultSet)
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        while (rs.next()) {

            InitInfoGetReqRequestBO record = new InitInfoGetReqRequestBO();

            REUANoList noList = new REUANoList();
            noList.add(new REUANo(rs.getShort("A_XFERUA_NO")));
            record.setReUaNoList(noList);
            record.setXferId(new XferId(rs.getString("A_XFER_ID")));
            record.setIpAddress(new IpAddress(rs.getString("A_IP_ADDRESS")));
            list.add(record);

        }
        return list;
    }
}

/*
 * $Log: InitInfoGetReqRequestSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */