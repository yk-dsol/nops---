package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkUpdateDAO;

/**
 * <p>[概 要] 端末状態CDを更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractDblinkUpdateDAO
 */
public final class UpdateTermPosCdDAO extends AbstractDblinkUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateTermPosCdDAO.java,v 1.5 2017/06/19 08:36:47 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末状態CD更新処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public UpdateTermPosCdDAO(String newFunctionName, String newUserId) {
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

        TerminalBO param = (TerminalBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("UPDATE ");
        sb.append(DBUtil.createUpdHint("", "UpdateTermPosCdDAO"));
        sb.append("E_TERM");
        if (param.getReverseOpcAccessFlg()) {
            sb.append(getDblinkName());
        }

        sb.append(" SET ");
        sb.append("A_TERM_POS_CD = " + TermPosCdConstants.TROUBLE + ", ");
        sb.append("A_REC_TIMESTAMP = SYSDATE, ");
        sb.append("A_REC_UPDATE_ID = ? ");

        sb.append("WHERE ");
        sb.append("A_TERM_ID  = ? AND ");
        sb.append("A_USERKBN_CD <> ? AND ");
        sb.append("(A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " OR ");
        sb.append("A_TERM_POS_CD = " + TermPosCdConstants.BASIC + ") ");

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

        TerminalBO param = (TerminalBO)ibo;

        int index = 1;

        ps.setString(index++, param.getRecUpdateId());
        ps.setString(index++, param.getTermId());
        ps.setInt(index++, param.getTermSbt());

        return ps;
    }
}

/*
 * $Log: UpdateTermPosCdDAO.java,v $
 * Revision 1.5  2017/06/19 08:36:47  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 端末接続処理関連（サーバ側）.xlsのNo.58の反映
 *
 */