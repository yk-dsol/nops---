package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;

/**
 * <p>[概 要] 個別監視フラグを更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/3/9 CWK2-0154SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/3/9 戸谷 孝太郎 CWK2-0154SI3 性能改善
 * @see AbstractUpdateDAO
 */
public final class UpdateKansiFlgDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateKansiFlgDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "個別監視フラグ更新処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(UpdateKansiFlgDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public UpdateKansiFlgDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();

        sb.append("UPDATE ");
        sb.append(DBUtil.createUpdHint("", "UpdateKansiFlgDAO"));
        sb.append("E_TERM TERM ");

        sb.append("SET ");
        sb.append("TERM.A_KANSI_FLG = DECODE( ");

        sb.append("(SELECT ");
        //CWK2-0154SI3 修正開始
        sb.append("/*+ INDEX(E_KTERM_KOAREA E_KTERM_KOAREA_N1) */ ");
        //CWK2-0154SI3 修正終了
        sb.append("COUNT(A_KTERM_KOAREA_ID) ");
        sb.append("FROM ");
        sb.append("E_KTERM_KOAREA ");
        sb.append("WHERE A_TERM_ID = TERM.A_TERM_ID) , ");
        sb.append("0, ?, ?), ");
        sb.append("A_REC_TIMESTAMP = SYSDATE, ");
        sb.append("A_REC_UPDATE_ID = ? ");

        sb.append("WHERE ");
        sb.append("(TERM.A_KTERM_SBT = ? OR ");
        sb.append("TERM.A_KTERM_SBT = ?) ");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        UpdatePublishingParameterBO param = (UpdatePublishingParameterBO)ibo;

        int index = 1;

        ps.setInt(index++, KansiFlagConstants.BASIC);
        ps.setInt(index++, KansiFlagConstants.INDIVIDUAL);
        ps.setString(index++, param.getRecUpdateId());
        ps.setInt(index++, KTermSbtConstants.MONITORING);
        ps.setInt(index++, KTermSbtConstants.PINPOINT);

        return ps;
    }
}

/*
 * $Log: UpdateKansiFlgDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */