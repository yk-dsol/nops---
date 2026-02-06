package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import java.sql.SQLException;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// v3_2-365 追加行
import jp.co.ntt_f.ops.common.constants.TokuiInfoUmConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoGetReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.ServcntInfoBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 情報転送装置情報取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56,v3_2-365 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2007/11/08 原口 雅則 v3_1-56,v3_2-365 変更
 */
public class InfoTransEquipInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoTransEquipInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(InfoTransEquipInfoGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置情報取得処理ビジネスコンポネント";

    /**
     * サービスセンタ情報取得結果が該当データなしの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CE01009 = "CE01009";

    /**
     * 情報転送装置情報取得結果が該当データなしの場合のメッセージＩＤです。
     */
    // v3_1-56 変更行
    //private static final String MESSAGE_ID_CE01002 = "CE01002";
    private static final String MESSAGE_ID_CE01012 = "CE01012";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public InfoTransEquipInfoGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 情報転送装置情報取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        try {

            if (MHH.isDebug()) {
                MHH.debug("情報転送装置情報取得処理ビジネスコンポネント開始");
            }

            // 情報転送装置情報取得要求電文取得
            InfoTransEquipInfoGetReqMsgBO requestBO = (InfoTransEquipInfoGetReqMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 情報転送装置情報取得応答電文取得
            InfoTransEquipInfoGetReplyMsgBO responseBO = (InfoTransEquipInfoGetReplyMsgBO) context
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // select データアクセスオブジェクト
            AbstractSelectDAO selectDAO;

            // select 結果のコレクション
            List result;

            // データアクセスオブジェクトの作成
            selectDAO = new ServcntInfoGetDAO(requestBO.getUserId());

            // パラメータの作成
            ServcntInfoSrchReqBO paramBO = new ServcntInfoSrchReqBO();
            paramBO.setScCd(requestBO.getScCd());

            if (MHH.isDebug()) {
                MHH.debug("サービスセンタ情報取得パラメータ [" + paramBO.toString() + "]");
                MHH.debug("サービスセンタ情報取得 開始");
            }

            // サービスセンタ情報取得実行
            result = (List) selectDAO.select(conn, paramBO);

            if (MHH.isDebug()) {
                MHH.debug("サービスセンタ情報取得 終了");
                MHH.debug("サービスセンタ情報取得結果 " + result.toString());
            }

            int size = result.size();

            if (MHH.isDebug()) {
                MHH.debug("サービスセンタ情報取得 件数[" + size + "]");
            }

            if (0 < size) {

                ServcntInfoBO servcntInfoBO =
                                    (ServcntInfoBO)result.toArray()[0];

                // データアクセスオブジェクトの作成
                selectDAO = new InfoTransEquipInfoGetDAO(requestBO.getUserId());

                // パラメータの作成
                InfoTransEquipInfoSrchReqBO paramSrchBO = new InfoTransEquipInfoSrchReqBO();
                paramSrchBO.setSitenCd(requestBO.getSitenCd());
                paramSrchBO.setEigyoCd(requestBO.getEigyoCd());
                paramSrchBO.setScCd(requestBO.getScCd());
                paramSrchBO.setBillId(requestBO.getBillId());

                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置情報取得パラメータ [" + paramSrchBO.toString() + "]");
                    MHH.debug("情報転送装置情報取得 開始");
                }

                // 情報転送装置情報取得実行
                result = (List) selectDAO.select(conn, paramSrchBO);

                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置情報取得 終了");
                    MHH.debug("情報転送装置情報取得結果 " + result.toString());
                }

                size = result.size();

                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置情報取得 件数[" + size + "]");
                }

                if (0 < size) {
                    // 結果電文・サービスセンタ情報を設定
                    responseBO.setServcntInfoBO(servcntInfoBO);

                    Object[] obj = result.toArray();
                    int length = obj.length;

                    // 結果電文・情報転送装置情報件数を設定
                    responseBO.setInfoTransEquipInfoNum(length);

                    // 結果電文・情報転送装置情報を設定
                    InfoTransEquipInfoBO[] infoTransEquipInfoBO =
                                    new InfoTransEquipInfoBO[length];
                    for (int i = 0; i < length; i++) {
                        infoTransEquipInfoBO[i] = (InfoTransEquipInfoBO)obj[i];
                        // v3_2-365 追加開始
                        // 特異情報有無（ビル）設定
                        int tokuiUm = (infoTransEquipInfoBO[i].isTokuiInfoBill() ? TokuiInfoUmConstants.ARI
                                : TokuiInfoUmConstants.NASI);
                        infoTransEquipInfoBO[i].setTokuiInfoFlgBill(tokuiUm);
                        // 特異情報有無（情報転送装置）設定
                        tokuiUm = (infoTransEquipInfoBO[i].isTokuiInfoXfer() ? TokuiInfoUmConstants.ARI
                                : TokuiInfoUmConstants.NASI);
                        infoTransEquipInfoBO[i].setTokuiInfoFlgXfer(tokuiUm);
                        // 特異情報有無（ＳＩＲＵ）設定
                        tokuiUm = (infoTransEquipInfoBO[i].isTokuiInfoSiru() ? TokuiInfoUmConstants.ARI
                                : TokuiInfoUmConstants.NASI);
                        infoTransEquipInfoBO[i].setTokuiInfoFlgSiru(tokuiUm);
                        // v3_2-365 追加終了
                    }
                    responseBO.setInfoTransEquipInfoBO(infoTransEquipInfoBO);

                    // 結果電文をコンポーネントコンテキストに格納
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

                    // 処理正常終了

                } else {
                    // 情報転送装置情報取得 件数が０件のとき

                    // 警告情報を結果電文へ格納
                    // v3_1-56 変更開始
                    //responseBO.setDialogMessageId(MESSAGE_ID_CE01002);
                    //responseBO.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CE01002));
                    responseBO.setDialogMessageId(MESSAGE_ID_CE01012);
                    responseBO.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CE01012));
                    // v3_1-56 変更終了
                    responseBO.setProcessResult(ProcessResultConstants.ERROR);
                    // 結果電文をコンポーネントコンテキストに格納
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                    // 失敗
                    throw new EscapeBusinessComponentException();
                }

            } else {
                // サービスセンタ情報取得 件数が０件のとき

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CE01009);
                responseBO.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CE01009));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException("SQLException", e);
        }

        if (MHH.isDebug()) {
            MHH.debug("情報転送装置情報取得処理ビジネスコンポネント終了");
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
 * $Log: InfoTransEquipInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */