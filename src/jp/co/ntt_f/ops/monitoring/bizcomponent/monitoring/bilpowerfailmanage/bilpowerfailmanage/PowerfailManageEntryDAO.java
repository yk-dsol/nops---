package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電管理Ｅに停電情報を登録するクラスです。</p>
 * <p>[詳 細] 警報電文の項目を登録します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/1/25 v2_2-18 新規
 * <p>[履 歴] 2007/2/27 CW22-0350SI 修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/24 大久保彰 初版
 * @author 2007/5/16 大久保彰 CW22-0350SI 修正
 */
public final class PowerfailManageEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailManageEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル停電管理登録";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "PowerfailManageEntryDAO");

    /**
     * 停電管理Ｅ登録ＳＱＬ文です。
     */
    private static final String INSERT_SQL =
        "INSERT" + HINT
        + "    INTO E_BILTEIDEN_MNG ("
        + "    A_BILTEIDEN_MNG_ID,"         // 停電ビル管理ID
        + "    A_BILL_ID,"                  // ビルID
        + "    A_SOTI_ID,"                  // 監視装置ID
        + "    A_SYO_TKEIHO_HAT_ID,"        // 初回発生警報ID
        + "    A_SYO_TKEIHO_HAT_DT,"        // 初回発生日時
        + "    A_SYO_TKEIHO_HAT_DT_SBT,"    // 初回発生日時識別
        + "    A_SYO_TKEIHO_HAT_KAKU_DT,"   // 初回発生確認日時
        + "    A_SYO_TKEIHO_FUK_ID,"        // 初回復旧警報ID
        + "    A_SYO_TKEIHO_FUK_KAKU_DT,"   // 初回復旧確認日時
        + "    A_TIDEN_NUM,"                // 停電回数
        + "    A_SAI_TKEIHO_HAT_ID,"        // 最新発生警報ID
        + "    A_SAI_TKEIHO_HAT_DT,"        // 最新発生日時
        + "    A_SAI_TKEIHO_HAT_DT_SBT,"    // 最新発生日時識別
        + "    A_SAI_TKEIHO_HAT_KAKU_DT,"   // 最新発生確認日時
        + "    A_SAI_TKEIHO_FUK_ID,"        // 最新復旧警報ID
        + "    A_SAI_TKEIHO_FUK_DT,"        // 最新復旧日時
        + "    A_SAI_TKEIHO_FUK_DT_SBT,"    // 最新復旧日時識別
        + "    A_SAI_TKEIHO_FUK_KAKU_DT,"   // 最新復旧確認日時
        + "    A_TOTAL_SEC,"                // 累積経過秒
        + "    A_TOTAL_DT_SBT,"             // 累積日時識別
        + "    A_REC_TIMESTAMP,"            // レコード更新日時
        + "    A_REC_UPDATE_ID)"            // レコード更新者
        + " VALUES"
        // CW22-0350SI 変更 開始
        //+ "    ( A_DATA_SA_EVENT_ID_SEQ.NEXTVAL,"
        + "    ( A_BILTEIDEN_MNG_ID_SEQ.NEXTVAL,"
        // CW22-0350SI 変更 終了
        + "     ?,?,?,?,?,?,?,?,?,?,"
        + "     ?,?,?,?,?,?,?,?,?,"
        + "     SYSDATE,'" + FunctionConstants.INFO_POWERFAILMANAGE_ID + "')";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailManageEntryDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public PowerfailManageEntryDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] 停電管理Ｅに登録するＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo 警報登録ビジネスオブジェクト
     * @return 停電管理Ｅ登録ＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {
        return INSERT_SQL;
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] 警報情報電文の項目を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo)
        throws SQLException {

        final int paramBillId = 1;
        final int paramSotiId = 2;
        final int paramFirstGenId = 3;
        final int paramFirstGenDt = 4;
        final int paramFirstGenDtSbt = 5;
        final int paramFirstGenMdt = 6;
        final int paramFirstRecvId = 7;
        final int paramFirstRecvMdt = 8;
        final int paramTeidenSu = 9;
        final int paramNewstGenId = 10;
        final int paramNewstGenDt = 11;
        final int paramNewstGenDtSbt = 12;
        final int paramNewstGenMdt = 13;
        final int paramNewstRecvId = 14;
        final int paramNewstRecvDt = 15;
        final int paramNewstRecvDtSbt = 16;
        final int paramNewstRecvMdt = 17;
        final int paramRuikeiSc = 18;
        final int paramRuisekiDtSbt = 19;

        PreparedStatementWrap wrap = new PreparedStatementWrap(newPs);

        PowerfailManageInfoBO entryBO = (PowerfailManageInfoBO) newBo;

        wrap.setString(paramBillId, entryBO.getBillId());                       // ビルID
        wrap.setString(paramSotiId, entryBO.getSotiId());                       // 監視装置ID
        wrap.setLongNull(paramFirstGenId, entryBO.getSyoTKeihoHatId());         // 初回発生警報ID
        wrap.setTimestamp(paramFirstGenDt, entryBO.getSyoTKeihoHatDt());        // 初回発生日時
        wrap.setIntNull(paramFirstGenDtSbt, entryBO.getSyoTKeihoHatDtSbt());    // 初回発生日時識別
        wrap.setTimestamp(paramFirstGenMdt, entryBO.getSyoTKeihoHatKakuDt());   // 初回発生確認日時
        wrap.setLongNull(paramFirstRecvId, entryBO.getSyoTKeihoFukId());        // 初回復旧警報ID
        wrap.setTimestamp(paramFirstRecvMdt, entryBO.getSyoTKeihoFukKakuDt());  // 初回復旧確認日時
        wrap.setIntNull(paramTeidenSu, entryBO.getTidenNum());                  // 停電回数
        wrap.setLongNull(paramNewstGenId, entryBO.getSaiTKeihoHatId());         // 最新発生警報ID
        wrap.setTimestamp(paramNewstGenDt, entryBO.getSaiTKeihoHatDt());        // 最新発生日時
        wrap.setIntNull(paramNewstGenDtSbt, entryBO.getSaiTKeihoHatDtSbt());    // 最新発生日時識別
        wrap.setTimestamp(paramNewstGenMdt, entryBO.getSaiTKeihoHatKakuDt());   // 最新発生確認日時
        wrap.setLongNull(paramNewstRecvId, entryBO.getSaiTKeihoFukId());        // 最新復旧警報ID
        wrap.setTimestamp(paramNewstRecvDt, entryBO.getSaiTKeihoFukDt());       // 最新復旧日時
        wrap.setIntNull(paramNewstRecvDtSbt, entryBO.getSaiTKeihoFukDtSbt());   // 最新復旧日時識別
        wrap.setTimestamp(paramNewstRecvMdt, entryBO.getSaiTKeihoFukKakuDt());  // 最新復旧確認日時
        wrap.setIntNull(paramRuikeiSc, entryBO.getTotalSec());                  // 累積経過秒
        wrap.setIntNull(paramRuisekiDtSbt, entryBO.getTotalDtSbt());            // 累積日時識別

        return newPs;
    }

}

/*
 * $Log: PowerfailManageEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
