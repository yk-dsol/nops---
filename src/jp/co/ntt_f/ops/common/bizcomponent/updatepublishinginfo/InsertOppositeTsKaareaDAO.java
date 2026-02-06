package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0312PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheInsertDAO;
//CWK2-0312PT2 修正終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対象設定用個別確認区域を自センタから、対向センタに登録する処理を行います。</p>
 * <p>[詳 細] 通常運用時のみ登録します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/7/13 CWK2-0312PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 榎本 只広
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0312PT2 バグ修正
 * @see AbstractDisableStatementCacheInsertDAO
 */
//CWK2-0312PT2 修正開始
//public final class InsertOppositeTsKaareaDAO extends AbstractInsertDAO {
public final class InsertOppositeTsKaareaDAO extends AbstractDisableStatementCacheInsertDAO {
//CWK2-0312PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertOppositeTsKaareaDAO.java,v 1.4 2017/06/26 09:16:53 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT_OPPOSITE_TS_KAAREA";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertOppositeTsKaareaDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertOppositeTsKaareaDAO(String newFunctionName, String newUserId) {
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

        MesrTerminalBO param = (MesrTerminalBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT ");
        sb.append(DBUtil.createInsHint("", "InsertOppositeTsKaareaDAO"));

        sb.append("INTO ");
        sb.append("E_TS_KAAREA" + param.getDbLinkNmInsert() + " ");  //対象設定用個別確認区域

        sb.append("SELECT ");
        sb.append(" (A_TS_KAAREA_ID_SEQ.NEXTVAL" + param.getDbLinkNmInsert() + ") ");
        sb.append(",AREA.A_SITEN_CD ");
        sb.append(",AREA.A_EIGYO_CD ");
        sb.append(",AREA.A_SC_CD ");
        sb.append(",AREA.A_BILL_ID ");
        sb.append(",? ");
        sb.append(",? ");
        sb.append(",SYSDATE ");
        sb.append(",? ");
        sb.append("FROM E_TS_KAAREA AREA ");

        sb.append("WHERE AREA.A_TERM_ID = ? ");
        sb.append("AND AREA.A_USERKBN_CD = ? ");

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

        MesrTerminalBO param = (MesrTerminalBO)ibo;
        int index = 1;
        // 対象設定用個別確認区域への登録情報
        ps.setString(index++, param.getTermId());              //端末管理ID
        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分ＣＤ
        ps.setString(index++, param.getRecUpdateId());         //レコード更新者

        // 条件
        ps.setString(index++, param.getTermId());              //端末管理ID
        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分ＣＤ

        return ps;
    }
}

/*
 * $Log: InsertOppositeTsKaareaDAO.java,v $
 * Revision 1.4  2017/06/26 09:16:53  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */