package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.sql.SQLException;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.BilEquipInfoSrchRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItem;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItemGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItemGetReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItemSrchRsltBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態情報項目取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class OpeStatInfoItemGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoItemGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoItemGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報項目取得処理ビジネスコンポネント";

    /**
     * 処理結果（ビル・設備情報 該当データなし）です。
     */
    private static final String RESULT_NODATA_BILEQUIP = "0001";

    /**
     * 処理結果（運転状態情報項目該当なし）です。
     */
    private static final String RESULT_NODATA_OPESTATINFOITEM = "0003";

    /**
     * 処理結果（監視エリア対象外）です。
     */
    private static final String RESULT_OUTAREA = "0004";

    /**
     * お客様端末監視対象装置チェック結果件数が0件の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CC05005 = "CC05005";

    /**
     * ビル・設備情報取得結果が該当データなしの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CC05001 = "CC05001";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public OpeStatInfoItemGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 運転状態情報項目取得処理を実行します。</p>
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
            MHH.debug("運転状態情報項目取得処理ビジネスコンポネント開始");

            // 運転状態情報項目取得要求電文取得
            OpeStatInfoItemGetReqMsgBO requestBO = (OpeStatInfoItemGetReqMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 運転状態情報項目取得応答電文取得
            OpeStatInfoItemGetReplyMsgBO responseBO = (OpeStatInfoItemGetReplyMsgBO) context
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // select データアクセスオブジェクト
            AbstractSelectDAO selectDAO;

            // select 結果のコレクション
            List result;

            // データアクセスオブジェクトの作成
            selectDAO = new BilEquipInfoGetDAO(requestBO.getUserId());

            if (MHH.isDebug()) {
                MHH.debug("ビル・設備情報取得パラメータ [" + requestBO.toString() + "]");
            }

            MHH.debug("ビル・設備情報取得 開始");

            // ビル・設備情報取得実行
            result = (List) selectDAO.select(conn, requestBO);

            MHH.debug("ビル・設備情報取得 終了");

            if (MHH.isDebug()) {
                MHH.debug("ビル・設備情報取得結果 " + result.toString());
            }

            int size = result.size();

            if (MHH.isDebug()) {
                MHH.debug("ビル・設備情報取得 件数[" + size + "]");
            }
            if (0 < size) {

                BilEquipInfoSrchRsltBO bilEquipInfo = (BilEquipInfoSrchRsltBO)result.get(0);
                // ビル・設備情報を設定
                responseBO.setBilEquipInfoSrchRsltBO(bilEquipInfo);

                if (requestBO.getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER) {
                    // ユーザ区分ＣＤが“お客様端末”の場合

                    if (MHH.isDebug()) {
                        MHH.debug("ユーザ区分がお客様端末です[" + requestBO.getUserKbnCd()
                                        + "]");
                    }

                    // データアクセスオブジェクトの作成
                    selectDAO = new CustTermMonitorTargetEquipChkDAO(requestBO.getUserId());

                    if (MHH.isDebug()) {
                        MHH.debug("お客様端末監視対象装置チェック実行パラメータ [" + requestBO.toString() + "]");
                    }

                    MHH.debug("お客様端末監視対象装置チェック 開始");

                    // お客様端末監視対象装置チェック実行
                    result = (List) selectDAO.select(conn, requestBO);

                    MHH.debug("お客様端末監視対象装置チェック 終了");

                    size = ((Integer) result.get(0)).intValue();

                    if (MHH.isDebug()) {
                        MHH.debug("お客様端末監視対象装置チェック 件数[" + size + "]");
                    }

                    if (size == 0) {
                        // お客様端末監視対象装置チェック 件数が０件のとき

                        // 警告情報を結果電文へ格納
                        responseBO.setDialogMessageId(MESSAGE_ID_CC05005);
                        responseBO.setDialogMessage(MessageHandlerUtil
                                        .getMessage(MESSAGE_ID_CC05005));
                        responseBO.setProcessResult(RESULT_OUTAREA);
                        // 結果電文をコンポーネントコンテキストに格納
                        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                        // 失敗
                        throw new EscapeBusinessComponentException();
                    }
                }

                if (bilEquipInfo.getSotiIfCd() != SotiIfCdConstants.SNMP) {
                    // ビル・設備情報の設備Ⅰ／Ｆ種別が“ＳＮＭＰ装置”以外の場合

                    // データアクセスオブジェクトの作成
                    selectDAO = new OpeStatInfoItemGetDAO(requestBO.getUserId());

                    if (MHH.isDebug()) {
                        MHH.debug("運転状態情報項目取得実行パラメータ [" + requestBO.toString() + "]");
                    }

                    MHH.debug("運転状態情報項目取得 開始");

                    // 運転状態情報項目取得実行
                    result = (List) selectDAO.select(conn, requestBO);

                    MHH.debug("運転状態情報項目取得 終了");

                    if (MHH.isDebug()) {
                        MHH.debug("運転状態情報項目取得 結果 [" + result.toString() + "]");
                    }

                    size = result.size();

                    if (MHH.isDebug()) {
                        MHH.debug("運転状態情報項目取得 件数[" + size + "]");
                    }

                    boolean noDataFlg = true;
                    if (0 < size) {
                        // 運転状態情報項目取得 件数が１件以上の場合

                        // 処理番号の存在チェック
                        for (int i = 0; i < size; i++) {
                            OpeStatInfoItem opeStatInfo = (OpeStatInfoItem)result.get(i);

                            if (opeStatInfo.getShoriNo().equals(requestBO.getShoriNo())) {
                                // 運転状態情報項目取得要求電文・処理番号と
                                // 運転状態情報項目取得結果・処理番号が一致する場合

                                // 運転状態情報項目該当あり
                                noDataFlg = false;
                                break;
                            }
                        }

                    } else {
                        // 運転状態情報項目取得 件数が０件の場合

                        // 運転状態情報項目該当なし
                        noDataFlg = true;
                    }

                    if (noDataFlg) {
                        // 運転状態情報項目該当なしの場合

                        // 該当なしの場合の運転状態情報項目検索結果を設定
                        OpeStatInfoItemSrchRsltBO opeStatInfoItemSrchRsltBO
                                                    = new OpeStatInfoItemSrchRsltBO();
                        opeStatInfoItemSrchRsltBO.setOpeStatInfoItemNum(size + 1);
                        OpeStatInfoItem[] opeStatInfoItem = new OpeStatInfoItem[size + 1];

                        for (int i = 0; i < size + 1; i++) {
                            if (i == size) {
                                opeStatInfoItem[i] = new OpeStatInfoItem();
                                opeStatInfoItem[i].setShoriNo("FF");
                                opeStatInfoItem[i].setSknkomokuNm("？？？？？？？？？？？");
                            } else {
                                opeStatInfoItem[i] = (OpeStatInfoItem)result.get(i);
                            }
                        }
                        opeStatInfoItemSrchRsltBO.setOpeStatInfoItem(opeStatInfoItem);
                        // 結果電文へ格納
                        responseBO.setOpeStatInfoItemSrchRsltBO(opeStatInfoItemSrchRsltBO);


                        // 警告情報を結果電文へ格納
                        responseBO.setDialogMessageId(MESSAGE_ID_CC05001);
                        responseBO.setDialogMessage(MessageHandlerUtil
                                        .getMessage(MESSAGE_ID_CC05001));
                        responseBO.setProcessResult(RESULT_NODATA_OPESTATINFOITEM);
                        // 結果電文をコンポーネントコンテキストに格納
                        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                        // 失敗
                        throw new EscapeBusinessComponentException();

                    } else {
                        // 運転状態情報項目該当ありの場合

                        // 運転状態情報項目検索結果を設定
                        OpeStatInfoItemSrchRsltBO opeStatInfoItemSrchRsltBO
                                                    = new OpeStatInfoItemSrchRsltBO();
                        opeStatInfoItemSrchRsltBO.setOpeStatInfoItemNum(size);
                        OpeStatInfoItem[] opeStatInfoItem = new OpeStatInfoItem[size];

                        for (int i = 0; i < size; i++) {
                            opeStatInfoItem[i] = (OpeStatInfoItem)result.get(i);
                        }
                        opeStatInfoItemSrchRsltBO.setOpeStatInfoItem(opeStatInfoItem);
                        // 結果電文へ格納
                        responseBO.setOpeStatInfoItemSrchRsltBO(opeStatInfoItemSrchRsltBO);
                    }

                } else {
                    // ビル・設備情報の設備Ⅰ／Ｆ種別が“ＳＮＭＰ装置”の場合

                    // “ＳＮＭＰ装置”の場合の運転状態情報項目検索結果を設定
                    OpeStatInfoItemSrchRsltBO opeStatInfoItemSrchRsltBO
                                                = new OpeStatInfoItemSrchRsltBO();
                    opeStatInfoItemSrchRsltBO.setOpeStatInfoItemNum(1);
                    OpeStatInfoItem[] opeStatInfoItem = new OpeStatInfoItem[1];
                    opeStatInfoItem[0] = new OpeStatInfoItem();
                    opeStatInfoItem[0].setShoriNo("00");
                    opeStatInfoItem[0].setSknkomokuNm("全項目");
                    opeStatInfoItemSrchRsltBO.setOpeStatInfoItem(opeStatInfoItem);
                    // 結果電文へ格納
                    responseBO.setOpeStatInfoItemSrchRsltBO(opeStatInfoItemSrchRsltBO);
                }
                // 処理正常終了
            } else {
                // ビル・設備情報取得 件数が０件のとき

                // ビル・設備情報検索結果を設定
                BilEquipInfoSrchRsltBO bo = getBilEquipInfoSrchRslt();
                // 結果電文へ格納
                responseBO.setBilEquipInfoSrchRsltBO(bo);

                // 運転状態情報項目検索結果を設定
                OpeStatInfoItemSrchRsltBO opeStatInfoItemSrchRsltBO
                                        = new OpeStatInfoItemSrchRsltBO();
                opeStatInfoItemSrchRsltBO.setOpeStatInfoItemNum(1);
                OpeStatInfoItem[] opeStatInfoItem = new OpeStatInfoItem[1];
                opeStatInfoItem[0] = new OpeStatInfoItem();
                opeStatInfoItem[0].setShoriNo("FF");
                opeStatInfoItem[0].setSknkomokuNm("？？？？？？？？？？？");
                opeStatInfoItemSrchRsltBO.setOpeStatInfoItem(opeStatInfoItem);
                // 結果電文へ格納
                responseBO.setOpeStatInfoItemSrchRsltBO(opeStatInfoItemSrchRsltBO);


                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CC05001);
                responseBO.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CC05001));
                responseBO.setProcessResult(RESULT_NODATA_BILEQUIP);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException("SQLException", e);
        }

        MHH.debug("運転状態情報項目取得処理ビジネスコンポネント終了");
    }


    /**
     * <p>[概 要] ビル・設備情報検索結果を返します。</p>
     * <p>[詳 細] ビル・設備情報検索結果が該当データなしの場合の
     *            ビル・設備情報検索結果を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル・設備情報検索結果
     */
    private BilEquipInfoSrchRsltBO getBilEquipInfoSrchRslt() {

        // ビル・設備情報検索結果を設定
        BilEquipInfoSrchRsltBO bo = new BilEquipInfoSrchRsltBO();
        // ブロック支店名称を設定
        bo.setSitenNm("？？？？？");
        // 県域支店名称を設定
        bo.setEigyoNm("？？？？？");
        // サービスセンタ名称を設定
        bo.setScNm("？？？？？？？？？？");
        // ビル資産管理会社名称を設定
        bo.setBilSisnkaiNm("？？？？？？？？？？？？？？？？？？？？");
        // ビル名称を設定
        bo.setBillNm("？？？？？？？？？？？？");
        // ビル読み仮名を設定
        bo.setBillKnm("？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？");
        // ビルランクを設定
        bo.setBlrankNm("？");
        // 設置フロア名称を設定
        bo.setFloorNm("？？？？？");
        // 監視装置名称（共有）を設定
        bo.setSotNm1("？？？？？？？？？？？？？？？");
        // 監視装置名称（個別）を設定
        bo.setSotNm2("？？？？？？？？？？？？？？？");
        // 装置群名称を設定
        bo.setSotignNm("？？？？？？？？？？？？");
        // 設備資産管理会社名称を設定
        bo.setEquipSisnkaiNm("？？？？？？？？？？？？？？？？？？？？");
        // 設備資産管理事業所名称を設定
        bo.setEquipSisnjgshNm("？？？？？？？？？？？？？？？？？？？？");

        return bo;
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
 * $Log: OpeStatInfoItemGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */