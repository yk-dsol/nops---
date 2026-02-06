package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.relayctrl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 一般設備遠隔制御結果の通信異常登録永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class GeneralEquipRemoteCtrlResultCommTrblEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlResultCommTrblEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御結果の通信異常登録";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("",
                    "GeneralEquipRemoteCtrlResultCommTrblEntryDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(GeneralEquipRemoteCtrlResultCommTrblEntryDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "INSERT "
                    + HINT
                    + "INTO"
                    + " E_IPAN_REMCONTL_K"
                    + " ("
                    + " A_IPAN_REMCONTL_ID"
                    + ", A_TIME"
                    + ", A_ERROR_CD"
                    + ", A_SEIGYOFUKAINFO_CD"
                    + ", A_ENKSE_ID"
                    + ", A_REC_TIMESTAMP"
                    + ", A_REC_UPDATE_ID"
                    + " )"
                    + " VALUES"
                    + " ("
                    + " ?"
                    + ", SYSDATE"
                    + ", ?"
                    + ", ''"
                    + ", ?"
                    + ", SYSDATE"
                    + ", ?"
                    + " )";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public GeneralEquipRemoteCtrlResultCommTrblEntryDAO(String userId) {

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

        GeneralEquipRemoteCtrlResultCommTrblEntryBO paramBO = (GeneralEquipRemoteCtrlResultCommTrblEntryBO) bo;

        ps.setLong(1, paramBO.getIpanRemcontlId());             // 一般設備遠隔制御結果ID
        ps.setString(2, ErrorCdConstants.MURE_COMM_ERROR);      // エラーCD
        ps.setLong(3, paramBO.getEnkseId());                    // 遠隔制御設定ID
        ps.setString(4, paramBO.getRecUpdateId());              // レコード更新者

        return ps;
    }
}

/*
 * $Log: GeneralEquipRemoteCtrlResultCommTrblEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
