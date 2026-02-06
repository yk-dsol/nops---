package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.math.BigDecimal;
import java.sql.SQLException;
//CWK2-0033PT2 削除開始
//import java.sql.Timestamp;
//CWK2-0033PT2 削除終了
import java.util.Calendar;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.UnitGetMethodCdConstants;
import jp.co.ntt_f.ops.common.constants.UnitGetTypeCdConstants;
//CWK2-0151FC 修正開始
import jp.co.ntt_f.ops.common.constants.UnitSuSyutkFlgConstants;
//import jp.co.ntt_f.ops.common.constants.UnitSyutkFlgConstants;
//CWK2-0151FC 修正終了
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] ユニット数取得処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/26 伊藤正顕 CWK2-0151FC対応。
 *            2006/06/01 伊藤正顕 CWK2-0033PT2対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/05/26 伊藤正顕 CWK2-0151FC 故障改修
 * @author 2006/06/01 伊藤正顕 CWK2-0033PT2 故障改修
 */
public final class UnitNumGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnitNumGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ユニット数取得処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0501";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(UnitNumGetBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "UnitNumGetBC";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PGNAME);

    /**
     * ユニット数です。
     */
    private int unitSu = 0;

    /**
     * 前レコードの監視装置IDです。
     */
    private String zenSotiId = null;

    /**
     * VCユニット運転状態以降かどうかを表します。
     */
    private int vcCounter = 0;

    //CWK2-0151FC 追加開始
    /**
     * ユニット数カウント終了フラグです。
     */
    private boolean unitCntEndFlag = false;
    //CWK2-0151FC 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UnitNumGetBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public UnitNumGetBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] ユニット数取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException ユニット数取得処理に失敗した場合
     * @throws EscapeBusinessComponentException ユニット数取得処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        try {
            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // ユニット数取得情報を取得
            UnitNumGetInfoBO recvBo = (UnitNumGetInfoBO) context
                            .get(UnitNumGetInfoBO.PARAM_KEY);
            // 前レコードの監視装置IDと現レコードの監視装置IDが異なる場合
            if (zenSotiId != null && !recvBo.getSotiId().equals(zenSotiId)) {
                // 監視装置編集
                sotiEdit(conn, recvBo, unitSu);
                // ユニット数を初期化する
                unitSu = 0;
                //CWK2-0151FC 追加開始
                // ユニット数カウント終了フラグを初期化する
                unitCntEndFlag = false;
                //CWK2-0151FC 追加終了
            }
            // ユニット数取得方法CDが"形式2" 且つ ユニット数取得対象フラグが"対象"の場合
            if (recvBo.getUnitgetmethodCd() == UnitGetMethodCdConstants.FORM2
                    //CWK2-0151FC 修正開始
                            //&& recvBo.getUnitSyutkFlg() == UnitSyutkFlgConstants.FLAG_ON) {
                            && recvBo.getUnitSyutkFlg() == UnitSuSyutkFlgConstants.FLAG_ON) {
                    //CWK2-0151FC 修正終了
                // ユニット数を1件加算
                unitSu++;

            } else if (recvBo.getUnitgettypeCd() == UnitGetTypeCdConstants.LOAD_NUMBER) {
                // 運転状態情報が形式３の場合
                if (recvBo.getUnitgettypeCd() == UnitGetTypeCdConstants.LOAD_NUMBER) {
                    BigDecimal data = new BigDecimal(recvBo.getOpe1().substring(4, 10).trim());
                    unitSu = unitSu + data.intValue();
                }

            //CWK2-0151FC 修正開始
//            } else if (recvBo.getUnitgetmethodCd() == UnitGetMethodCdConstants.FORM2_FORM3
//                            && recvBo.getUnitSyutkFlg() == UnitSyutkFlgConstants.FLAG_ON) {
//                // ユニット数取得方法CDが"形式2&形式3" 且つ ユニット数取得対象フラグが"対象"の場合
//                // 診断内容名称がNo以外ではじまる場合は処理を抜ける。
//                if (recvBo.getSindanNaiyoNm().startsWith("Ｎｏ") && vcCounter == 1) {
//                    // 形式2以降の形式3のレコードでユニット取得形式CDが"運転状態"の場合
//                    if ((recvBo.getOpe1().substring(0, 1)).equals("3")
//                                    && recvBo.getUnitgettypeCd() == UnitGetTypeCdConstants.OPERATION_STATE) {
//                        unitSu++;
//                        // 形式2以降の形式2のレコードでユニット数取得対象フラグが"対象"の場合
//                    } else if ((recvBo.getOpe1().substring(0, 1)).equals("2")
//                                    && recvBo.getUnitSyutkFlg() == UnitSyutkFlgConstants.FLAG_ON) {
//                        unitSu++;
//                    }
//                } else {
//                    if (vcCounter == 0) {
//                        // 初めての形式2
//                        vcCounter = 1;
//                    } else {
//                        // VCユニット運転状態以降のレコード
//                        vcCounter = 2;
//                    }
//                }
//            }
            } else if (recvBo.getUnitgetmethodCd() == UnitGetMethodCdConstants.FORM2_FORM3 && !unitCntEndFlag) {
                // ユニット数取得方法CDが"形式2&形式3" 且つ ユニット数カウント終了フラグが"false"の場合

                // 形式2以降の形式3のレコードでユニット取得形式CDが"運転状態"の場合
                if ((recvBo.getOpe1().substring(0, 1)).equals("3")
                                && recvBo.getUnitgettypeCd() == UnitGetTypeCdConstants.OPERATION_STATE) {
                    unitSu++;

                // 形式2以降の形式2のレコードの場合
                } else if ((recvBo.getOpe1().substring(0, 1)).equals("2")) {
                    if (recvBo.getUnitSyutkFlg() == UnitSuSyutkFlgConstants.FLAG_ON) {
                        // ユニット数取得対象フラグが "対象" の場合
                        unitSu++;

                    } else if (recvBo.getUnitSyutkFlg() == UnitSuSyutkFlgConstants.FLAG_START) {
                        // ユニット数取得対象フラグが "開始対象" の場合
                        unitSu = 0;

                    } else if (recvBo.getUnitSyutkFlg() == UnitSuSyutkFlgConstants.FLAG_END) {
                        // ユニット数取得対象フラグが "終了対象" の場合
                        unitCntEndFlag = true;
                    }
                }
            }
            //CWK2-0151FC 修正終了

            // 前レコードの監視装置IDとして現レコードの監視装置IDを代入
            zenSotiId = recvBo.getSotiId();
            UnitNumBO sendBo = new UnitNumBO();
            sendBo.setUnitSu(unitSu);
            if (MHH.isDebug()) {
                MHH.debug("ユニット数：" + unitSu);
            }
            // ユニット数を設定
            context.put(UnitNumBO.PARAM_KEY, sendBo);
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 監視装置編集処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態終了情報電文
     * @param unitSuTotal ユニット数集計結果
     * @throws SQLException DBエラー
     */
    private void sotiEdit(DBConnection conn, UnitNumGetInfoBO recvBo,
                    int unitSuTotal) throws SQLException {
        // 運転状態更新
        WhereClause where = new WhereClause();
        UpdateClause updateClause = new UpdateClause();
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.setComment(HINT_UPD);
        // 更新値
        updateClause.intColumn("A_UNIT_SU").setValue(unitSuTotal);
        // 現在日時を'yyyyMMdd'でセット
        Calendar cal = Calendar.getInstance();
        cal.clear(Calendar.HOUR_OF_DAY);
        cal.clear(Calendar.HOUR);
        cal.clear(Calendar.MINUTE);
        cal.clear(Calendar.SECOND);
        cal.clear(Calendar.MILLISECOND);
        //CWK2-0033PT2 修正開始
//        Timestamp time = new Timestamp((cal.getTime()).getTime());
//        updateClause.timestampColumn("A_UNIT_SYU_MDT").setValue(time);
        updateClause.timestampColumn("A_UNIT_SYU_MDT").setSysdate();
        //CWK2-0033PT2 修正終了
        updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updateClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        // 更新条件
        where.stringColumn("A_SOTI_ID").equal(zenSotiId);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        // 処理実行
        SimpleSQLExecuter
                        .update(conn, "E_SOTI", updateClause, where, hintClauseUpd, true);
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}
/*
 * $Log: UnitNumGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */