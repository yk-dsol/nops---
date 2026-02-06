package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ComAlarmBSeriesInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IComAlarmBilStatGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 共有警報（Ｂ系）情報取得（他ビル）永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class ComAlarmBSeriesInfoGetOtherBilDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComAlarmBSeriesInfoGetOtherBilDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共有警報（Ｂ系）情報取得（他ビル）";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
        "ComAlarmBSeriesInfoGetOtherBilDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(ComAlarmBSeriesInfoGetOtherBilDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ComAlarmBSeriesInfoGetOtherBilDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sql = new StringBuffer();

        sql.append("SELECT");
        sql.append(HINT);
        sql.append(" KE.A_SOTI_ID");
        sql.append(" ,KE.A_KEIHOUSBT_CD");
        sql.append(" FROM E_KEIHO_KANREN KE");
        sql.append(" ,E_KEIHO HK");
        sql.append(" WHERE KE.A_BILL_ID = ?");
        sql.append(" AND KE.A_MB_FLG = " + MbFlgConstants.BKUPRE);
        sql.append(" AND HK.A_KEIHO_ID = KE.A_KEIHO_ID");
        sql.append(" AND EXISTS(");
        sql.append(" SELECT 1 FROM E_KANNIRE KA"); 
        sql.append(" WHERE KA.A_KANNIRE_ID = KE.A_SOTI_ID");
        sql.append(" AND KA.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" )");
        return sql.toString();
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        IComAlarmBilStatGetBO paramBO = (IComAlarmBilStatGetBO) bo;

        int index = 1;

        // パターン 1
        ps.setString(index++, paramBO.getBillId());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rsw.next()) {

            // 共有警報（B系）情報取得結果
            ComAlarmBSeriesInfoGetBO rsltBO = new ComAlarmBSeriesInfoGetBO();

            // 監視装置ID
            rsltBO.setSotiId(rsw.getString("A_SOTI_ID"));
            // 警報種別CD
            rsltBO.setKeihousbtCd(rsw.getIntNull("A_KEIHOUSBT_CD"));
            list.add(rsltBO);

        }

        return list;
    }

}


/*
 * $Log: ComAlarmBSeriesInfoGetOtherBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */