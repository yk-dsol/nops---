package jp.co.ntt_f.ops.publishing.bizcomponent.support.operatorfirstactionsupport.NoticeInfoKanniPublish;

import java.net.InetAddress;
import java.sql.SQLException;
import java.util.ArrayList;
//CW32-0396SI 追加開始
import java.util.HashMap;
//CW32-0396SI 追加終了
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TermTuchiConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 配信先端末決定処理のビジネスコンポーネントの骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2008/01/19 v3_2-35 新規<br>
 *            2008/03/27 CW32-0396SI 修正<br>
 *            2008/04/03 CW32-0407SI 修正<br>
 *            2008/04/03 CW32-0444SI 修正<br>
 *            2017/07/10 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2008,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2008/01/19 宮澤 宇寛 初版
 * @author 2008/03/27 宮澤 宇寛 CW32-0396SI 修正
 * @author 2008/04/03 宮澤 宇寛 CW32-0407SI 修正
 * @author 2008/04/03 宮澤 宇寛 CW32-0444SI 修正
 * @author 2017/07/10 陳 ろ III-V1-5-1 変更。
 */
public abstract class AbstractJudgePublishTermBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractJudgePublishTermBC.java,v 1.3 2017/07/10 05:36:45 chin Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(KanniPublishBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "配信先端末決定処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractJudgePublishTermBC() {
        super();
    }

    /**
    * <p>[概 要] 配信先決定処理です。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * <p>[履 歴] 2017/07/10 III-V1-5-1 変更。</p>
    * @param conn コネクション
    * @param pubDecBo 配信先決定処理入力情報
    * @return lst     配信先端末リスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
    */
    public List publishingTermDecide(DBConnection conn, PublishingDecideInputBO pubDecBo)
                                      throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始");
        }

        ArrayList lst = new ArrayList();
        PublishingTerminalBO bo = new PublishingTerminalBO();

        //配信先決定処理入力情報．通知端末種別ＣＤが１（監視端末）、
        //または３（監視端末＋統制端末）の場合
        if (pubDecBo.getKtermSbt() == TermTuchiConstants.MONITORING
            || pubDecBo.getKtermSbt() == TermTuchiConstants.MONITORING_CONTROL) {

            //配信先決定処理入力情報のグループＩＤが設定されていない場合
            if (pubDecBo.getTermGroupId() == NullValueConstants.LONG_NULL) {

                //配信先ピンポイント端末取得処理を呼び出す
                lst.addAll(getPublishPpntTerm(pubDecBo, conn));

                if (lst.isEmpty()) {

                    //CW32-0407SI 変更開始
                    //CW32-0444SI 変更開始
                    //取得件数が０件の場合は処理を終了
                    //return lst;
                    //CW32-0444SI 変更終了
                    try {
                        //配信先予備端末取得dao生成
                        SelectPublishSpareTermDAO sparedao = new SelectPublishSpareTermDAO();

                        // III-V1-5-1 追加開始
                        // BO内の東西OPC識別CDを一時保存
                        int tempOpcSbtCd = pubDecBo.getOpcSbtCd();
                        int opcSbtCd = NullValueConstants.INT_NULL;
                        // サーバ管理検索のため、自サーバの東西OPC識別CDを取得し、BOにセットする
                        opcSbtCd = OperatingSiteStateManager.getSiteSbtCd(conn);
                        pubDecBo.setOpcSbtCd(opcSbtCd);
                        // III-V1-5-1 追加終了
                        //配信先予備端末を取得し、配信先端末リストに追加する。
                        lst.addAll(getUdgenTargetInfo(sparedao, pubDecBo, conn));

                        if (MHH.isDebug()) {
                            MHH.debug("配信先予備端末取得処理の結果リスト" + lst);
                        }
                        // III-V1-5-1 追加行
                        // サーバ管理検索後、一時保存された東西OPC識別CDをセットし直す
                        pubDecBo.setOpcSbtCd(tempOpcSbtCd);

                    // III-V1-5-1 追加開始
                    } catch (SQLException e) {
                        throw new BusinessComponentException(e.getMessage(), e);
                    // III-V1-5-1 追加終了
                    } catch (BusinessComponentException e) {
                        throw new BusinessComponentException(e.getMessage(), e);
                    }
                    //CW32-0407SI 変更終了
                }
            //配信先決定処理入力情報のグループＩＤが設定されている場合
            } else {

                //配信先監視端末取得処理を呼び出す
                lst.addAll(getPublishNoKeiKbnMonitorTerm(pubDecBo, conn));

            }
        }

        //配信先決定処理入力情報の通知端末種別ＣＤが２（統制端末）、
        //または３（監視端末＋統制端末）の場合
        if (pubDecBo.getKtermSbt() == TermTuchiConstants.CONTROL
                    || pubDecBo.getKtermSbt() == TermTuchiConstants.MONITORING_CONTROL) {

            //配信先基本統制端末取得処理を呼び出す
            lst.addAll(getPublishBaseCtrl(pubDecBo, conn));

        }

        //結果リストが空の場合は処理終了
        if (lst.isEmpty()) {
            return lst;
        }
        //同一端末の重複を削除し、自ホストにつながる端末の取得処理を呼び出す
        lst = compareIpAdress(pubDecBo, lst);

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
        }

        return lst;
    }

    /**
     * <p>[概 要] 配信先ピンポイント端末取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pubDecBo 配信先決定処理入力情報
     * @param conn コネクション
     * @return ret 取得結果リスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList getPublishPpntTerm(PublishingDecideInputBO pubDecBo,
                                             DBConnection conn)throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("配信先ピンポイント端末取得処理開始");
        }

        SelectPublishPpntTermDAO dao = new SelectPublishPpntTermDAO();
        ArrayList ret = new ArrayList();
        try {

            //配信先ピンポイント端末を取得し、配信先端末リストに追加する。
            ret = getUdgenTargetInfo(dao, pubDecBo, conn);

            if (MHH.isDebug()) {
                MHH.debug("配信先ピンポイント端末取得処理の結果リスト" + ret);
            }

        } catch (BusinessComponentException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        return ret;

    }

    /**
     * <p>[概 要] 配信先監視端末(監視警報区分なし)取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pubDecBo 配信先決定処理入力情報
     * @param conn コネクション
     * @return ret 取得結果リスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList getPublishNoKeiKbnMonitorTerm(PublishingDecideInputBO pubDecBo,
                                                        DBConnection conn)throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("配信先監視端末(監視警報区分なし)取得処理開始");
        }

        ArrayList ret = new ArrayList();
        SelectPublishNoKeiKbnMonitorTermDAO dao = new SelectPublishNoKeiKbnMonitorTermDAO();

        try {

            //監視警報区分のないピンポイント端末以外の監視端末、
            //及び個別監視が設定されている統制措置者端末を取得し、配信先端末リストに追加する。
            ret = getUdgenTargetInfo(dao, pubDecBo, conn);

            if (MHH.isDebug()) {
                MHH.debug("配信先監視端末(監視警報区分なし)取得処理の結果リスト" + ret);
            }

        } catch (BusinessComponentException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        //取得件数が０件の場合
        if (ret.isEmpty()) {

            //配信先監視端末取得処理を呼び出す
            ret = getPublishMonitorTerm(pubDecBo, conn);

        }

        //取得件数が１件以上の場合
        return ret;
    }

    /**
     * <p>[概 要] 配信先監視端末取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-1 変更。</p>
     * @param pubDecBo 配信先決定処理入力情報
     * @param conn コネクション
     * @return ret 取得結果リスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList getPublishMonitorTerm(PublishingDecideInputBO pubDecBo,
                                                        DBConnection conn)throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("配信先監視端末（監視警報区分：４（通信異常））取得処理開始");
        }

        ArrayList ret = new ArrayList();
        SelectPublishMonitorTermDAO dao = new SelectPublishMonitorTermDAO();

        //警報区分：４を設定
        pubDecBo.setKeihouKbn(KeihouKbnConstants.COMM_TROUBLE);

        try {

            //監視警報区分が４（通信異常）のピンポイント端末以外の監視端末、
            //及び個別監視が設定されている統制措置者端末を取得し、配信先端末リストに追加する。
            ret = getUdgenTargetInfo(dao, pubDecBo, conn);

            if (MHH.isDebug()) {
                MHH.debug("配信先監視端末（監視警報区分：４（通信異常））取得処理の結果リスト" + ret);
            }

            if (!ret.isEmpty()) {

                //取得件数が１件以上の場合、結果リストを返却
                return ret;
            }

            //警報区分：３を設定
            pubDecBo.setKeihouKbn(KeihouKbnConstants.POWER_FAILURE);
            //監視警報区分が３（停電）のピンポイント端末以外の監視端末、
            //及び個別監視が設定されている統制措置者端末を取得し、配信先端末リストに追加する。
            ret = getUdgenTargetInfo(dao, pubDecBo, conn);

            if (MHH.isDebug()) {
                MHH.debug("配信先監視端末（監視警報区分：３（停電））取得処理の結果リスト" + ret);
            }

            if (!ret.isEmpty()) {

                //取得件数が１件以上の場合、結果リストを返却
                return ret;
            }

            if (MHH.isDebug()) {
                MHH.debug("配信先監視端末（監視警報区分：１（故障））取得処理開始");
            }

            //警報区分：１を設定
            pubDecBo.setKeihouKbn(KeihouKbnConstants.TROUBLE);

            //監視警報区分が１（故障）のピンポイント端末以外の監視端末、
            //及び個別監視が設定されている統制措置者端末を取得し、
            ret = getUdgenTargetInfo(dao, pubDecBo, conn);

            if (MHH.isDebug()) {
                MHH.debug("配信先監視端末（監視警報区分：１（故障））取得処理の結果リスト" + ret);
            }

            if (!ret.isEmpty()) {

                //取得件数が１件以上の場合、結果リストを返却
                return ret;
            }

            //配信先予備端末取得dao生成
            SelectPublishSpareTermDAO sparedao = new SelectPublishSpareTermDAO();

            // III-V1-5-1 追加開始
            // BO内の東西OPC識別CDを一時保存
            int tempOpcSbtCd = pubDecBo.getOpcSbtCd();
            int opcSbtCd = NullValueConstants.INT_NULL;
            // サーバ管理検索のため、自サーバの東西OPC識別CDを取得し、BOにセットする
            opcSbtCd = OperatingSiteStateManager.getSiteSbtCd(conn);
            pubDecBo.setOpcSbtCd(opcSbtCd);
            // III-V1-5-1 追加終了
            //配信先予備端末を取得し、配信先端末リストに追加する。
            ret = getUdgenTargetInfo(sparedao, pubDecBo, conn);

            if (MHH.isDebug()) {
                MHH.debug("配信先予備端末取得処理の結果リスト" + ret);
            }
            // III-V1-5-1 追加行
            // サーバ管理検索後、一時保存された東西OPC識別CDをセットし直す
            pubDecBo.setOpcSbtCd(tempOpcSbtCd);

        // III-V1-5-1 追加開始
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        // III-V1-5-1 追加終了
        } catch (BusinessComponentException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        //結果リストを返却
        return ret;
    }

    /**
     * <p>[概 要] 配信先基本統制端末取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-1 変更。</p>
     * @param pubDecBo 配信先決定処理入力情報
     * @param conn コネクション
     * @return  ret 取得結果リスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList getPublishBaseCtrl(PublishingDecideInputBO pubDecBo,
                                               DBConnection conn)throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("配信先基本統制端末取得処理開始");
        }

        ArrayList ret = new ArrayList();
        SelectPublishBaseCtrlDAO dao = new SelectPublishBaseCtrlDAO();

        try {
            // III-V1-5-1 追加開始
            // BO内の東西OPC識別CDを一時保存
            int tempOpcSbtCd = pubDecBo.getOpcSbtCd();
            int opcSbtCd = NullValueConstants.INT_NULL;
            // サーバ管理検索のため、自サーバの東西OPC識別CDを取得し、BOにセットする
            opcSbtCd = OperatingSiteStateManager.getSiteSbtCd(conn);
            pubDecBo.setOpcSbtCd(opcSbtCd);
            // III-V1-5-1 追加終了
            //配信先統制端末を取得し、配信先端末リストに追加する。
            ret = getUdgenTargetInfo(dao, pubDecBo, conn);

            if (MHH.isDebug()) {
                MHH.debug("配信先基本統制端末取得処理の結果リスト" + ret);
            }
            // III-V1-5-1 追加行
            // サーバ管理検索後、一時保存された東西OPC識別CDをセットし直す
            pubDecBo.setOpcSbtCd(tempOpcSbtCd);

        // III-V1-5-1 追加開始
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        // III-V1-5-1 追加終了
        } catch (BusinessComponentException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

       return ret;
    }

    /**
     * <p>[概 要] 同一端末の重複を削除し、自ホストにつながる端末を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 比較処理の他、同一端末の重複の削除を行う。</p>
     * @param pubDecBo 配信先決定処理入力情報
     * @param publishTermList 配信先端末情報
     * @return returnList 結果リスト
     */
    private ArrayList compareIpAdress(PublishingDecideInputBO pubDecBo, ArrayList publishTermList) {


        if (MHH.isDebug()) {
            MHH.debug("同一端末の重複を削除し、自ホストにつながる端末の取得処理開始");
        }

        //返却リスト
        ArrayList returnList = new ArrayList();

        //CW32-0396SI 追加開始
        //端末IDを格納するマップ
        HashMap termIdAddMap = new HashMap();
        //CW32-0396SI 追加終了

        //以下の処理を取得した配信先端末リストの件数分行う。
        for (int i = 0; i < publishTermList.size(); i++) {

            //配信先端末リストから１件分の配信先端末情報を取得する。
            PublishingTerminalBO publishTermInfo = (PublishingTerminalBO)publishTermList.get(i);

            //CW32-0396SI 追加開始
            String termId = publishTermInfo.getTermId();
            //CW32-0396SI 追加終了

            //配信サーバのＩＰアドレスと自ホストＩＰアドレスが一致する場合
            if (publishTermInfo.getPublishIpAddress().equals(pubDecBo.getSenderIpAddress())) {

                //CW32-0396SI 追加開始
                //同一の端末IDが存在しない場合
                if (!termIdAddMap.containsKey(termId)) {

                    //端末IDを溜めるマップへ追加します。
                    termIdAddMap.put(termId, termId);
                    //CW32-0396SI 追加終了

                    //配信先端末リストを返却リストへ追加。
                    returnList.add(publishTermInfo);

                //CW32-0396SI 追加開始
                }
                //CW32-0396SI 追加終了
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("同一端末の重複を削除し、自ホストにつながる端末の取得処理の結果リスト" + returnList);
        }

        return returnList;
    }

    /**
     * <p>[概 要] daoを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dao 検索処理を実行するDAOオブジェクト
     * @param edit 処理対象の警報情報
     * @param conn コネクション
     * @return targetList 検索結果
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList getUdgenTargetInfo(
            AbstractSelectDAO dao,
            PublishingDecideInputBO edit,
            DBConnection conn)
        throws BusinessComponentException {

        // 検索結果を格納します。
        ArrayList targetList = null;

        // 検索処理を実行します。
        try {
            targetList = (ArrayList)dao.select(conn, edit);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        return targetList;
    }


    /**
     * <p>[概 要] 自ホストのIPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return returnIpAddress 自端末のIPAddress
     */
     public String getHostIpAddress() {
        String returnIpAddress = null;
        String ipAddress1 = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
        String ipAddress2 = getMyIpAddress();

        if (MHH.isDebug()) {
            MHH.debug("■ipAddress1:" + ipAddress1);
            MHH.debug("■ipAddress2:" + ipAddress2);
        }

        if (ipAddress1 != null) {
            returnIpAddress = ipAddress1;
        } else if (ipAddress2 != null) {
            returnIpAddress = ipAddress2;
        } else {

            // 取得できなかった場合。
            if (MHH.isDebug()) {
                MHH.debug("IPアドレスの取得が出来ませんでした。");
            }
        }

        return returnIpAddress;
    }

    /**
     * <p>[概 要] 自端末のIPAddressの取得を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自端末のIPAddress
     */
    private String getMyIpAddress() {

        String strIpAddress = null;
        try {
            strIpAddress = InetAddress.getLocalHost().getHostAddress();
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("自端末のIPアドレスの取得に失敗しました。");
            }
            strIpAddress = null;
        }
        return strIpAddress;
    }
}
/*
 * $Log: AbstractJudgePublishTermBC.java,v $
 * Revision 1.3  2017/07/10 05:36:45  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
