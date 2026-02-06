package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.YokusiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 放電待ちタイマ中復旧情報更新クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class DischargeWaitingRestUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DischargeWaitingRestUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "放電待ちタイマ中復旧情報更新クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "DischargeWaitingRestUpdDAO");

    /**
     * 更新用のSQL文です。
     */
    private StringBuffer updateSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DischargeWaitingRestUpdDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public DischargeWaitingRestUpdDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // BOから警報識別詳細CDを取得します。
        AbstractEditAlarmInfoGroup param = (AbstractEditAlarmInfoGroup)bo;
        KeihoSistCd keihoSist = param.getAlarmInfoGroup().getKeihoSistCd();

        final String id = FunctionConstants.MSK_MANAGE_ID;  // 機能ID
        final int sbt = YokusiSbtCdConstants.HOUDEN_MATI;   // 待ち種別CD = "放電待ち"

        updateSQL = new StringBuffer();
        updateSQL.append("UPDATE ").append(HINT).append(" E_MATI_TIMER");
        updateSQL.append(  " SET A_RECV_ID = ?");                              // 1 復旧警報ID
        updateSQL.append(     ", A_REC_TIMESTAMP = SYSDATE");                  //   レコード更新日時
        updateSQL.append(     ", A_REC_UPDATE_ID = '").append(id).append("'"); //   レコード更新者
        updateSQL.append(" WHERE A_YOKUSISBT_CD = ").append(sbt);              //   待ち種別CD
        updateSQL.append(  " AND A_GEN_ID = (SELECT A_KEIHO_ID");              //   発生警報ID
        updateSQL.append(                    " FROM E_KEIHO");
        updateSQL.append(                   " WHERE A_SOTI_ID = ?");           // 2 監視装置ID
        updateSQL.append(                     " AND A_KEIHOUSBT_CD = ?");      // 3 警報種別CD
        updateSQL.append(                     " AND A_KEIHOU_CD = ?");         // 4 警報内容CD
        updateSQL.append(                     " AND A_KEIHO_SIBT_CD = ?");     // 5 警報識別CD

        if (keihoSist.isNull()) {
            updateSQL.append(                 " AND A_KEIHO_SIST_CD IS NULL"); // 6 警報識別詳細CD
        } else {
            updateSQL.append(                 " AND A_KEIHO_SIST_CD = ?");     // 6 警報識別詳細CD
        }

        updateSQL.append(")");


        return updateSQL.toString();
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
        throws SQLException {

        // 受け取るのは警報情報です。
        AbstractEditAlarmInfoGroup param = (AbstractEditAlarmInfoGroup)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setLongNull(1, param.getKeihoId());                                   // 1 復旧警報ID
        psWrap.setString(2, param.getAlarmInfoGroup().getSotiId().getValue());       // 2 監視装置ID
        psWrap.setIntNull(3, param.getAlarmInfoGroup().getKeihouSbtCd().getValue()); // 3 警報種別CD
        psWrap.setIntNull(4, param.getAlarmInfoGroup().getKeihouCd().getValue());    // 4 警報内容CD
        psWrap.setIntNull(5, param.getAlarmInfoGroup().getKeihoSibtCd().getValue()); // 5 警報識別CD

        if (!param.getAlarmInfoGroup().getKeihoSistCd().isNull()) {
            psWrap.setIntNull(6, param.getAlarmInfoGroup().getKeihoSistCd().getValue()); // 6 警報識別詳細CD
        }

        return ps;
    }

}

/*
 * $Log: DischargeWaitingRestUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
