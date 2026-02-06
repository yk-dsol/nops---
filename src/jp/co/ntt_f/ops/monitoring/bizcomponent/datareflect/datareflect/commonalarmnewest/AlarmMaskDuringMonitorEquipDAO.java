package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.commonalarmnewest;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskStatNewstProcDivConstants;

/**
 * <p>[概 要] マスク中の監視装置状態管理Enを更新するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/08/28 CWK2-0114 PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class AlarmMaskDuringMonitorEquipDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskDuringMonitorEquipDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置状態管理En更新処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createUpdHint("", "AlarmMaskDuringMonitorEquipDAO");

    /**
     * 更新用のSQL文です。
     */
    private static final String UPDATE_SQL =
        "UPDATE " + HINT + " E_SOTI_POS_MNG"
        +  " SET "
        +     "A_KEIHO_MASK_POS_FLG = ?, "  // 1 警報マスク状態フラグ
        +     "A_REC_TIMESTAMP    = SYSDATE, "  // レコード更新日時
        +     "A_REC_UPDATE_ID    = '" + FunctionConstants.DATA_REFLECT_ID + "'"  // レコード更新者
        +  " WHERE A_BILL_ID = ?"                 // 2 ビルID
        +    " AND A_KEIHO_MASK_POS_FLG = ?"; // 3 警報マスク状態フラグ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskDuringMonitorEquipDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public AlarmMaskDuringMonitorEquipDAO(String newFunctionName, String newUserId) {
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
        return UPDATE_SQL;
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

        // 受け取るのは通信経路共有ビル格納クラスです。
        MaskStatNewstBO param = (MaskStatNewstBO)bo;
        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);

        if (param.getProcCd() == MaskStatNewstProcDivConstants.MASK_CANCEL_STOP) {
            // マスク状態最新化処理区分が解除・中断の場合
            wrap.setInt(1, KeihoMskPosFlgConstants.FLG_SUSPEND);       // 1 警報マスク状態フラグ(中断中)
            wrap.setInt(3, KeihoMskPosFlgConstants.FLG_MSK);           // 3 警報マスク状態フラグ(マスク中)
        } else {
            // マスク状態最新化処理区分が再開の場合
            wrap.setInt(1, KeihoMskPosFlgConstants.FLG_MSK);           // 1 警報マスク状態フラグ(マスク中)
            wrap.setInt(3, KeihoMskPosFlgConstants.FLG_SUSPEND);       // 3 警報マスク状態フラグ(中断中)
        }
        wrap.setString(2, param.getBillId());           // 2 ビルID

        return ps;
    }
}

/*
 * $Log: AlarmMaskDuringMonitorEquipDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
