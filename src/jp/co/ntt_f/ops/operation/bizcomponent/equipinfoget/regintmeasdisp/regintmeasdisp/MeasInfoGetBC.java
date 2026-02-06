package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
//CWK2-0243PT2 削除開始
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0243PT2 削除終了
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IMeasInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IMeasInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.MeasInfoBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 計測情報取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/04 CWK2-0243PT2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/07/04 伊藤 正顕 CWK2-0243PT2 故障改修
 */
public class MeasInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MeasInfoGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測情報取得処理ビジネスコンポネント";

    /**
     * 計測情報取得処理実行パラメータのバインドキーです。
     * <code>MeasInfoGetBC</code> を実行する際は
     * <code>BusinessComponentContext</code> に
     * このバインドキーで必ず設定する必要があります。
     */
    static final String REQUEST_BO_KEY = "MeasInfoGetBO";

    /**
     * 計測情報取得処理結果のバインドキーです。
     * <code>MeasInfoGetBC</code> を実行する際は <code>BusinessComponentContext</code>
     * にこのバインドキーで必ず設定する必要があります。
     */
    static final String RESPONSE_BO_KEY = "MeasInfoGetRsltBO";

    //CWK2-0243PT2 削除開始
//    /**
//     * 通信異常の場合のメッセージＩＤです。
//     */
//    private static final String MESSAGE_ID_COMM_TRBL = "CC01008";
//
//    /**
//     * 業務規制中の場合のメッセージＩＤです。
//     */
//    private static final String MESSAGE_ID_RGLT_DURING = "CC01009";
    //CWK2-0243PT2 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public MeasInfoGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 計測情報取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        try {

            // 計測情報取得処理実行パラメータを取得
            IMeasInfoGetBO requestBO = (IMeasInfoGetBO)context.get(REQUEST_BO_KEY);

            // 計測情報取得処理結果を取得
            IMeasInfoGetRsltBO responseBO = (IMeasInfoGetRsltBO)context.get(RESPONSE_BO_KEY);

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 計測情報取得
            MeasInfoGetDAO measInfoGetDAO = new MeasInfoGetDAO(requestBO.getUserId());
            List measInfoList = (List)measInfoGetDAO.select(conn, requestBO);

            //CWK2-0243PT2 削除開始
//            // 計測値エラーコード（通信異常）判定フラグ
//            boolean commTroubleFlg = false;
//            // 計測値エラーコード（業務規制中）判定フラグ
//            boolean rgltDuringFlg = false;
            //CWK2-0243PT2 削除終了

            List editMeasInfoList = new ArrayList();

            for (int i = 0; i < measInfoList.size(); i++) {

                // 計測情報取得結果
                MeasInfoBO result = (MeasInfoBO)measInfoList.get(i);
                MeasInfoBO measInfoBO = new MeasInfoBO();
                int keisokuErrCd = result.getKeisokuErrCd();
                if (MHH.isDebug()) {
                    MHH.debug("計測情報 : [ " + i + " ]件目");
                    MHH.debug("計測値エラーコード: [ " + keisokuErrCd + " ]");
                    MHH.debug("検索結果 : [ " + result.toString() + " ]");
                }
                //CWK2-0243PT2 削除開始
//                if (keisokuErrCd == KeisokuErrCdConstants.COMMUNICATION_TROUBLE) {
//                    // 計測値エラーコードが「通信異常」の場合
//                    commTroubleFlg = true;
//                    if (result.getKeisokuCd() == NullValueConstants.INT_NULL) {
//                        continue;
//                    }
//                }
//                if (keisokuErrCd == KeisokuErrCdConstants.REGULATION_DURING) {
//                    // 計測値エラーコードが「業務規制中」の場合
//                    rgltDuringFlg = true;
//                }
                //CWK2-0243PT2 削除終了

                // 監視装置ID
                measInfoBO.setDivId(result.getDivId());
                // 計測内容CD
                measInfoBO.setKeisokuCd(result.getKeisokuCd());
                // 計測内容名称
                measInfoBO.setKeisokuNm(result.getKeisokuNm());
                // 計測端子種別CD
                measInfoBO.setKeisokutansisbtCd(result.getKeisokutansisbtCd());
                // 計測単位CD
                measInfoBO.setKeisokutaniCd(result.getKeisokutaniCd());
                // 計測単位名称
                if (keisokuErrCd == KeisokuErrCdConstants.NORMAL
                  || keisokuErrCd == KeisokuErrCdConstants.COMMUNICATION_TROUBLE
                  || keisokuErrCd == KeisokuErrCdConstants.REGULATION_DURING) {
                    // 計測値エラーコードが「正常」、「通信異常」または「業務規制中」の場合
                    measInfoBO.setKeisokutaniNm(result.getKeisokutaniNm());
                }
                // 極性
                measInfoBO.setKyokusei(result.getKyokusei());
                // 計測値
                if (keisokuErrCd == KeisokuErrCdConstants.NORMAL
                  || keisokuErrCd == KeisokuErrCdConstants.COMMUNICATION_TROUBLE
                  || keisokuErrCd == KeisokuErrCdConstants.REGULATION_DURING) {
                    // 計測値エラーコードが「正常」、「通信異常」または「業務規制中」の場合
                    measInfoBO.setKeisoku(result.getKeisoku());
                }
                // 計測値エラーコード
                measInfoBO.setKeisokuErrCd(result.getKeisokuErrCd());
                // 計測値エラー名称
                if (keisokuErrCd != KeisokuErrCdConstants.COMMUNICATION_TROUBLE) {
                    // 計測値エラーコードが「通信異常」以外の場合
                    measInfoBO.setKeisokuErrNm(result.getKeisokuErrNm());
                }
                if (MHH.isDebug()) {
                    MHH.debug("編集結果 : [ " + measInfoBO.toString() + " ]");
                }
                editMeasInfoList.add(measInfoBO);
            }
            // 計測情報設定
            responseBO.setMeasInfoBO((MeasInfoBO[])editMeasInfoList.toArray(new MeasInfoBO[editMeasInfoList.size()]));

            AbstractCsMessage responseMessage = (AbstractCsMessage)responseBO;
            // 処理結果
            responseMessage.setProcessResult(ProcessResultConstants.NORMAL);

            //CWK2-0243PT2 削除開始
//            if (commTroubleFlg) {
//                // 「通信異常」が存在する場合
//                responseMessage.setDialogMessageId(MESSAGE_ID_COMM_TRBL);
//                responseMessage.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_COMM_TRBL));
//            } else if (rgltDuringFlg) {
//                // 「業務規制中」が存在する場合
//                responseMessage.setDialogMessageId(MESSAGE_ID_RGLT_DURING);
//                responseMessage.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_RGLT_DURING));
//            }
            //CWK2-0243PT2 削除終了

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }
}

/*
 * $Log: MeasInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */