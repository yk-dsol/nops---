package jp.co.ntt_f.ops.operation.bizcomponent.support.makeropen.makeropensetuplist;

import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.sophia.AbstractSophiaResponseMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JohoSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.makeropen.makeropensetuplist.MakerOpenSetupListBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.common.equipmonitorequipjudge.SComEquipMonitorEquipJudgeBC;
import jp.co.ntt_f.ops.operation.bizcomponent.support.common.equipmonitorequipjudge.SComEquipMonitorEquipJudgeBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.IMakerOpenSetupListRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.MakerOpenSetupListSophiaReqBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.MakerOpenSetupListSophiaResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] メーカ公開設定一覧情報取得のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class MakerOpenSetupListBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MakerOpenSetupListBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "メーカ公開設定一覧情報取得ビジネスコンポーネント";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "F050100";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * 開始ログのメッセージ ID です。(一時的に追加)
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MakerOpenSetupListBC.class);

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "MakerOpenSetupListBC";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHintComment("MakerOpenSetupListBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public MakerOpenSetupListBC(BusinessComponentContext componentContext) {
            super(componentContext);
    }

    /**
     * <p>[概 要] ビジネスロジックを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {
        // CS間メッセージ(要求／応答)
        MakerOpenSetupListBO csMessage = (MakerOpenSetupListBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // データコネクション
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 開始ログを出力する
        writeLog(context, START_MESSAGE, new String[]{FUNCTION_NAME});

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }

        /*
         * 設備ID取得処理
         */
        // ビジネスオブジェクト生成
        SComEquipMonitorEquipJudgeBO scomEmejbo = new SComEquipMonitorEquipJudgeBO();

        // 監視装置IDをリストに設定し、ビジネスオブジェクトに格納
        List sotiIdList = new ArrayList();
        sotiIdList.add(csMessage.getKansiSetubiId().trim());
        scomEmejbo.setSotiIdList(sotiIdList);

        // 対応装置種別CDをリストに設定し、ビジネスオブジェクトに格納
        List taiouSotisbtCdList = new ArrayList();
        taiouSotisbtCdList.add(csMessage.getTaiouSotisbtCd());
        scomEmejbo.setTaiouSotisbtCdList(taiouSotisbtCdList);
        context.put(SComEquipMonitorEquipJudgeBO.PARAM_KEY, scomEmejbo);

        // 共通クラスから設備IDを取得
        SComEquipMonitorEquipJudgeBC scomEmejbc = new SComEquipMonitorEquipJudgeBC(context);
        scomEmejbc.action();
        List list = scomEmejbo.getSetubiIdList();

        String setubiId = null;
        for (Iterator it = list.iterator(); it.hasNext();) {
            setubiId = (String) it.next();
            if (setubiId != null && !setubiId.equals("")) { break; }
        }

        /*
         * 設備管理側のメーカ情報取得処理
         */
        // 設備管理側の検索結果
        List sophiaResult = null;
        // RMIの機能を呼び出す
        csMessage = getSophiaData(csMessage, setubiId);

        // 重複要素を除去したものをsohiaの検索結果とする
        sophiaResult = listDistinct(csMessage.getResult(), MakerOpenSetupListBO.MAKER_CD_KEY);

        if (MHH.isDebug()) {
            MHH.debug("result：" + csMessage.getResult());
            MHH.debug("sophiaResult：" + sophiaResult);
        }

        /*
         * 設備監視側に公開済みのメーカ情報取得処理
         */
        // 設備監視側の検索結果
        List nopsResult = null;
        if (csMessage.getTaiouId() != NullValueConstants.LONG_NULL) {
            // 発行修正モードの場合(対応基本IDがnullでない)
            try {
                // DAOを呼び出します。
                MakerOpenSetupListDAO dao = new MakerOpenSetupListDAO();
                // メーカ公開情報一覧検索実行
                nopsResult = (List)dao.select(conn, csMessage);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

        } else {
            // 関連付けモードの場合
            nopsResult = listDistinct(csMessage.getPuslishMakerList(), MakerOpenSetupListBO.MAKER_CD_KEY);
        }


        // 設備管理側の検索結果と設備監視側の検索結果をマージして、レスポンスBOにセットする
        csMessage.setResult(marge(sophiaResult, nopsResult));

        // エラー判定
        if (csMessage.getResult().size() == 0) {
            // 検索結果が0件の場合はダイアログ非表示
            csMessage.setProcessResult(ProcessResultConstants.NORMAL);
            // レスポンスをコンテキストに登録
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, csMessage);

        } else {
            csMessage.setProcessResult(ProcessResultConstants.NORMAL);
            // レスポンスをコンテキストに登録
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, csMessage);
        }
    }

    /**
     * <p>[概 要] List内からkeyで指定した要素が重複するMAPを除去します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param targetList 対象リスト
     * @param key 重複判定のためのキー項目
     * @return 重複要素を除去したリスト
     */
    private List listDistinct(List targetList, String key) {

        // 重複要素を取り除いたリスト
        List returnList = new ArrayList();

        for (int i = 0; i < targetList.size(); i++) {

            int j = 0;
            for (j = 0; j < returnList.size(); j++) {

                if (((Map)targetList.get(i)).get(key).equals(
                    ((Map)returnList.get(j)).get(key))) {
                    break;
                }
            }

            // 要素を返却用リストに追加
            if (j == returnList.size()) {
                returnList.add(targetList.get(i));
            }
        }
        return returnList;
    }

    /**
     * <p>[概 要] 設備監視側のメーカ情報と設備管理側のメーカ情報をマージします</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sophiaResult 検索する要素を持つリスト
     * @param nopsData 検索対象となるリスト
     * @return list2内に存在したlist1内の要素を格納したリスト
     */
    private List marge(List sophiaResult, List nopsData) {

        // 返却用リスト
        List returnList = new ArrayList();

        // 公開済みメーカが格納されるリスト
        List sophiaPublish = new ArrayList();
        // 未公開メーカが格納されるリスト
        List sophiaUnPublish = new ArrayList();

        for (int i = 0; i < sophiaResult.size(); i++) {
            // 検索のキーとする文字列を取得
            String sophiaMekerCd = (String)(((Map)sophiaResult.get(i)).get(MakerOpenSetupListBO.MAKER_CD_KEY));

            int j = 0;
            boolean publishFlg = false;
            for (j = 0; j < nopsData.size(); j++) {

                // 比較対象とする文字列
                String nopsMakerCd = (String)(((Map)nopsData.get(j)).get(MakerOpenSetupListBO.MAKER_CD_KEY));
                // キーを比較
                if (sophiaMekerCd.equals(nopsMakerCd)) {
                    // sophia検索結果内のメーカがnopsの検索結果リストに存在する（公開済み）の場合

                    // 公開済みリストに追加
                    Map sophiaPublishRecord = (Map)sophiaResult.get(i);
                    sophiaPublishRecord.put(MakerOpenSetupListBO.PUBLISH_STATE_KEY,
                                            Integer.toString(JohoSbtFlgConstants.FLAG_ON));
                    sophiaPublish.add(sophiaResult.get(i));
                    // 公開済みの要素をnops検索結果リストから除去
                    nopsData.remove(j);
                    publishFlg = true;
                    break;
                }
            }
            // 公開済みの判定
            if (!publishFlg) {
                // 未公開リストに追加
                Map sophiaUnPublishRecord = (Map)sophiaResult.get(i);
                sophiaUnPublishRecord.put(MakerOpenSetupListBO.PUBLISH_STATE_KEY,
                                          Integer.toString(JohoSbtFlgConstants.FLAG_OFF));
                sophiaUnPublish.add(sophiaResult.get(i));
            }
        }

        returnList.addAll(sophiaPublish);
        returnList.addAll(nopsData);
        returnList.addAll(sophiaUnPublish);

        return returnList;
    }

    /**
     * <p>[概 要] RMIの機能を呼び出し、結果を取得します。</p>
     * <p>[詳 細] Sophia側で起こったエラーの処理はこのメソッドで行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csBo CS間メッセージ
     * @param setubiId 設備ID
     * @return CS間レスポンス
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private MakerOpenSetupListBO getSophiaData(MakerOpenSetupListBO csBo, String setubiId)
            throws BusinessComponentException, EscapeBusinessComponentException {

        //リモートオブジェクトの取得
        IMakerOpenSetupListRMI obj = null;
        //リモートオブジェクトの実行結果
        AbstractSophiaResponseMessage result = null;

        // SOPHIAへのリクエスト
        MakerOpenSetupListSophiaReqBO sreq = new MakerOpenSetupListSophiaReqBO();
        // SOPHIAからのレスポンス
        MakerOpenSetupListSophiaResBO sres = new MakerOpenSetupListSophiaResBO();

        // CS間リクエストをSOPHIAリクエストへ設定する。
        sreq.setKansiSetubiId(csBo.getKansiSetubiId());
        sreq.setTaiouId(new Long(csBo.getTaiouId()));
        sreq.setTaiouSotisbtCd(csBo.getTaiouSotisbtCd());
        sreq.setEigyoCd(new Integer(csBo.getEigyoCd()));
        sreq.setOpcSbtCd(csBo.getOpcSbtCd());
        sreq.setUserId(csBo.getUserId());
        sreq.setSetubiId(setubiId);

        try {
            // リモートインターフェースを取得
            obj = (IMakerOpenSetupListRMI)getRemoteObject(IMakerOpenSetupListRMI.BIND_NAME);
            // リモートからデータを取得
            result = obj.getData(sreq, sres);
        } catch (RemoteException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        sres = (MakerOpenSetupListSophiaResBO)result;

         // 例外処理
        if (sres.getDialogMessageId() == null &&  sres.getDialogMessage() == null) {
            // エラーメッセージが設定されていなければ、リモート側は正常終了
            // SOPHIAのレスポンスをCS間レスポンスへデータを移す。
            csBo.setResult(sres.getResult());
            csBo.setProcessResult(ProcessResultConstants.NORMAL);

        } else {
            //エラー電文
            csBo.setDialogMessageId(sres.getDialogMessageId());
            csBo.setDialogMessage(sres.getDialogMessage());
            csBo.setProcessResult(ProcessResultConstants.ERROR);
            super.getBusinessComponentContext().put(ICsMessage.RESPONSE_MESSAGE_KEY, csBo);
            throw new EscapeBusinessComponentException();
        }

        return csBo;
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param msgValues メッセージ編集パラメータ
     */
    public void writeLog(BusinessComponentContext context, String msgId, Object[] msgValues) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setMessageValues(msgValues);
        logHelper.writeLog();
    }

}

/*
 * $Log: MakerOpenSetupListBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */