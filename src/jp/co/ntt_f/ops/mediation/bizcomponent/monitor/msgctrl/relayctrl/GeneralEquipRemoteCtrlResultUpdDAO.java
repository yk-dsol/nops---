package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.relayctrl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 一般設備遠隔制御結果の更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class GeneralEquipRemoteCtrlResultUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlResultUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御結果の更新";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("",
                    "GeneralEquipRemoteCtrlResultUpdDAO");

    /**
     * SELECTのヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("",
                    "GeneralEquipRemoteCtrlResultUpdDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(GeneralEquipRemoteCtrlResultUpdDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "UPDATE "
                    + HINT
                    + "E_IPAN_REMCONTL_K"
                    + " SET"
                    + " A_TIME =?"                      // 時計情報
                    + ", A_ERROR_CD = ?"                // エラーＣＤ
                    + ", A_SEIGYOFUKAINFO_CD = ''"      // 制御不可情報ＣＤ
                    + ", A_REC_TIMESTAMP = SYSDATE"     // レコード更新日時
                    + ", A_REC_UPDATE_ID = ?"           // レコード更新者
                    + " WHERE"
                    + " A_IPAN_REMCONTL_ID = ?"         // 一般設備遠隔制御結果ＩＤ
                    + " AND"
                    + " A_ENKSE_ID = ?";                // 遠隔制御設定ＩＤ


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public GeneralEquipRemoteCtrlResultUpdDAO(String userId) {

        super(FUNCTION_NAME, userId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return SQL;
    }


    /**
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT_LOCK);
        sql.append(" A_IPAN_REMCONTL_ID");
        sql.append(" FROM");
        sql.append(" E_IPAN_REMCONTL_K");           // 一般遠隔制御結果
        sql.append(" WHERE ");
        sql.append(" A_IPAN_REMCONTL_ID = ?");      // 一般遠隔制御結果ID
        sql.append(" AND");
        sql.append(" A_ENKSE_ID = ?");              // 遠隔制御設定ID
        sql.append(" FOR UPDATE NOWAIT");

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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        GeneralEquipRemoteCtrlResultUpdBO paramBO = (GeneralEquipRemoteCtrlResultUpdBO) bo;

        ps.setTimestamp(1, paramBO.getTime());          // 時計情報
        ps.setString(2, paramBO.getErrorCd());          // エラーCD
        ps.setString(3, paramBO.getRecUpdateId());      // レコード更新者
        ps.setLong(4, paramBO.getIpanRemcontlId());     // 一般設備遠隔制御結果ID
        ps.setLong(5, paramBO.getEnkseId());            // 遠隔制御設定ID

        return ps;
    }


    /**
     * <p>[概 要] レコードロック用SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setLockParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        GeneralEquipRemoteCtrlResultUpdBO paramBO = (GeneralEquipRemoteCtrlResultUpdBO) bo;

        ps.setLong(1, paramBO.getIpanRemcontlId());     // 一般設備遠隔制御結果ID
        ps.setLong(2, paramBO.getEnkseId());            // 遠隔制御設定ID

        return ps;
    }
}

/*
 * $Log: GeneralEquipRemoteCtrlResultUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
