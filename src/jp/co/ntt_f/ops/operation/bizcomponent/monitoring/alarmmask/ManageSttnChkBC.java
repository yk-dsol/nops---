package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

import java.sql.SQLException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
// III-V1-5-1 削除行
//import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.InputChecker;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.common.constants.AlarmMaskResultConstants;
import jp.co.ntt_f.ops.operation.common.constants.AlarmMaskUpdKindConstants;
import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReplyBO;
import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 各チェック処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE21.0.8, Raspberry 1.4.2, WebLogic 14.1.2, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2012/08/30 NPS-SI-NF-002 対応。
 *            2017/05/15 III-V1-5-1 変更。</p>
 * <p>        2026/03/17 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 鈴木 貞祥
 * @author 2012/08/30 林 範そく NPS-SI-NF-002 対応
 * @author 2017/05/15 李 恵真 III-V1-5-1 変更
 * @author 2026/03/17 市川 伸悟 IV-V1-2-1 対応
 */
final class ManageSttnChkBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManageSttnChkBC.java,v 1.6 2017/06/27 05:08:06 h-lee Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
    = MessageHandlerUtil.getMessageHandlingHelper(ManageSttnChkBC.class);

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "各チェック処理";

    /**
     * 桁数（ＩＰアドレス）。
     */
    private static final int LENGTH_IPADDRESS = 39;

    /**
     * 桁数（セッションＩＤ＋画面ＩＤ）。
     */
    // NPS-SI-NF-002 修正行
    //private static final int LENGTH_SESSIDFRAMEID = 25;
    private static final int LENGTH_SESSIDFRAMEID = 34;

    /**
     * 桁数（ユーザＩＤ）。
     */
    private static final int LENGTH_USERID = 15;

    /**
     * 桁数（東西ＯＰＣ識別ＣＤ）。
     */
    private static final int LENGTH_OPCSBTCD = 1;

    /**
     * 桁数（ユーザ名称）。
     */
    private static final int LENGTH_USERNAME = 30;

    /**
     * 桁数（ユーザ所属会社名）。
     */
    private static final int LENGTH_COMPANYNM = 40;

    /**
     * 桁数（ユーザ所属部署名）。
     */
    private static final int LENGTH_NmBUSYONM = 60;

    /**
     * 桁数（更新種別）。
     */
    private static final int LENGTH_UPDKIND = 1;

    /**
     * 桁数（繰り返し回数、警報マスク設定ID）。
     */
    private static final int LENGTH_REPEATKEIHOMSKID = 4;

    /**
     * 桁数（警報マスク設定ID）。
     */
    private static final int LENGTH_KEIHOMSKID = 16;

    /**
     * 桁数（作業開始日時）。
     */
    private static final int LENGTH_ISGUJISISYMD = 14;

    /**
     * 桁数（作業終了日時）。
     */
    private static final int LENGTH_ISGUJISIEYMD = 14;

    /**
     * 桁数（繰り返し回数、監視装置ID）。
     */
    private static final int LENGTH_REPEATSOTIID = 4;

    /**
     * 桁数（監視装置ID）。
     */
    private static final int LENGTH_SOTIID = 32;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ManageSttnChkBC(BusinessComponentContext context) {
        super(context);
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

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("[MSCBC_Start] " + this.getClass().getName());
        }

        //BOの作成
        AlarmMaskSetupReqBO receivedMessage = (AlarmMaskSetupReqBO)context.get(
                ISoapMessage.REQUEST_MESSAGE_KEY);

        //警報マスク設定通知電文入力パラメータチェック。
        //１．入力必須チェック
        if (inputChk(receivedMessage)) {
            //警報マスク設定応答電文の設定
            setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.PARAMERR);
            throw new EscapeBusinessComponentException();
        }
        //２．桁数チェック
        if (lengthChk(receivedMessage)) {
            //警報マスク設定応答電文の設定
            setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.PARAMERR);
            throw new EscapeBusinessComponentException();
        }
        //３．属性チェック
        if (attribChk(receivedMessage)) {
            //警報マスク設定応答電文の設定
            setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.PARAMERR);
            throw new EscapeBusinessComponentException();
        }
        //４．設定値チェック
        if (setupChk(receivedMessage.getOpcSbtCd(), receivedMessage.getUpdKind())) {
            //警報マスク設定応答電文の設定
            setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.PARAMERR);
            throw new EscapeBusinessComponentException();
        }
        //５．関連チェック
        String relatedChkResult = "";  // 関連チェックの戻り値
        try {
            relatedChkResult = relatedChk(context, receivedMessage);
            if (!relatedChkResult.equals(AlarmMaskResultConstants.NORMAL)) {
                //警報マスク設定応答電文の設定
                setAlarmMaskSetupReplyBO(context, relatedChkResult);
                throw new EscapeBusinessComponentException();
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        //運用状況チェック
        //コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // III-V1-5-1 削除開始
        ////東西ＯＰＣ識別コード（サーバー）の取得
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //String primaryOpcSbtCd = String.valueOf(dscProxy.getPrimaryOpcSbtCd());

        ////DBの作成
        //EandwOPCStatSelectDAO eandwOPCStatSelectDAO
        //    = new EandwOPCStatSelectDAO(receivedMessage.getUserId());
        ////BOの作成
        //EandwOPCStatChkBO eandwOPCStatChkBO = new EandwOPCStatChkBO();

        //eandwOPCStatChkBO.setOpcSbtCd(primaryOpcSbtCd);
        // III-V1-5-1 削除終了

        try {
            // III-V1-5-1 変更開始
            //// 検索処理
            //List lst = (List)eandwOPCStatSelectDAO.select(conn, eandwOPCStatChkBO);
            //// 件数が０件の場合
            //if (lst.isEmpty()) {

            // 運用中サイトフラグ取得
            int osflg = OperatingSiteStateManager.getOperatingSiteFlg(conn);
            if (osflg ==  NullValueConstants.INT_NULL) {
                // 運用中サイトフラグを取得できない場合
            // III-V1-5-1 変更終了    
                //警報マスク設定応答電文の設定
                setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.DBERR);
                //ログの設定
                // III-V1-5-1 変更行
                //setErrorLogHelperLZ00108(receivedMessage.getUserId(), primaryOpcSbtCd);
                setErrorLogHelperLZ00108(receivedMessage.getUserId());
                throw new EscapeBusinessComponentException();
            }

            // III-V1-5-1 変更開始
            //// 激甚フラグの値を取得
            //EandwOPCStatChkBO row = (EandwOPCStatChkBO)lst.get(0);
            //int gekijinFlg = row.getGekijinFlg();

            //// 同一ＯＰＣの場合
            //if (receivedMessage.getOpcSbtCd().equals(primaryOpcSbtCd)) {
            //    if (gekijinFlg == GekijinFlgConstants.CHANGE_DELIVERY
            //            || gekijinFlg == GekijinFlgConstants.RETURN_RECEIPT) {

            // 自サーバが運用中サイトサーバかをチェック
            boolean isOperatingSite = OperatingSiteStateManager.isOperatingSite(conn);
            if(!isOperatingSite) {
                //自サーバが運用中サイトサーバではない場合
            // III-V1-5-1 変更終了    
                //警報マスク設定応答電文の設定
                setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.SVRE);
                // III-V1-5-1 変更開始
                //MHH.debug("激甚切替中エラー");
                MHH.debug("運用中サイトチェックエラー");
                // III-V1-5-1 変更終了
                throw new EscapeBusinessComponentException();
            }
            // III-V1-5-1 削除開始
            //// 別ＯＰＣの場合
            //} else {
            //    if (gekijinFlg != GekijinFlgConstants.SEVERE_OPERATION) {
            //        //警報マスク設定応答電文の設定
            //        setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.ACCESSINJST);
            //        MHH.debug("アクセスサイト不正エラー");
            //        throw new EscapeBusinessComponentException();
            //    }
            // }
            // III-V1-5-1 削除終了

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("[MSCBC_End]   " + this.getClass().getName());
        }

    }

    /**
     * <p>[概 要] 入力必須チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param receivedMessage 警報マスク設定リクエスト電文
     * @return TRUE:異常 FALSE:正常
     */
    private boolean inputChk(AlarmMaskSetupReqBO receivedMessage) {

        // ＩＰアドレス
        if (!InputChecker.necessityCheck(receivedMessage.getIpAddress())) {
            MHH.debug("ＩＰアドレスの必須入力エラー");
            return true;
        }
        // ユーザＩＤ
        if (!InputChecker.necessityCheck(receivedMessage.getUserId())) {
            MHH.debug("ユーザＩＤの必須入力エラー");
            return true;
        }
        // 東西ＯＰＣ識別ＣＤ
        if (!InputChecker.necessityCheck(receivedMessage.getOpcSbtCd())) {
            MHH.debug("東西ＯＰＣ識別ＣＤの必須入力エラー");
            return true;
        }
        // ユーザ名称
        if (!InputChecker.necessityCheck(receivedMessage.getUserName())) {
            MHH.debug("ユーザ名称の必須入力エラー");
            return true;
        }
        // 更新種別
        if (!InputChecker.necessityCheck(receivedMessage.getUpdKind())) {
            MHH.debug("更新種別の必須入力エラー");
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 桁数チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param receivedMessage 警報マスク設定リクエスト電文
     * @return TRUE:異常 FALSE:正常
     */
    private boolean lengthChk(AlarmMaskSetupReqBO receivedMessage) {

        // ＩＰアドレス
        if (!InputChecker.lengthCheck(receivedMessage.getIpAddress(), LENGTH_IPADDRESS)) {
            MHH.debug("ＩＰアドレスの桁数エラー");
            return true;
        }
        // セッションＩＤ＋画面ＩＤ
        if (!InputChecker.lengthCheck(receivedMessage.getSessIdFrameId(), LENGTH_SESSIDFRAMEID)) {
            MHH.debug("セッションＩＤ＋画面ＩＤの桁数エラー");
            return true;
        }
        // ユーザＩＤ
        if (!InputChecker.lengthCheck(receivedMessage.getUserId(), LENGTH_USERID)) {
            MHH.debug("ユーザＩＤの桁数エラー");
            return true;
        }
        // 東西ＯＰＣ識別ＣＤ
        if (receivedMessage.getOpcSbtCd().length() != LENGTH_OPCSBTCD) {
            MHH.debug("東西ＯＰＣ識別ＣＤの桁数エラー");
            return true;
        }
        // ユーザ名称
        if (!InputChecker.lengthCheck(receivedMessage.getUserName(), LENGTH_USERNAME)) {
            MHH.debug("ユーザ名称の桁数エラー");
            return true;
        }
        // ユーザ所属会社名
        if (!InputChecker.lengthCheck(receivedMessage.getCompanyNm(), LENGTH_COMPANYNM)) {
            MHH.debug("ユーザ所属会社名の桁数エラー");
            return true;
        }
        // ユーザ所属部署名
        if (!InputChecker.lengthCheck(receivedMessage.getBusyoNm(), LENGTH_NmBUSYONM)) {
            MHH.debug("ユーザ所属部署名の桁数エラー");
            return true;
        }
        // 更新種別
        if (receivedMessage.getUpdKind().length() != LENGTH_UPDKIND) {
            MHH.debug("更新種別の桁数エラー");
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 属性チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param receivedMessage 警報マスク設定リクエスト電文
     * @return TRUE:異常 FALSE:正常
     */
    private boolean attribChk(AlarmMaskSetupReqBO receivedMessage) {

        // 東西ＯＰＣ識別ＣＤ
        if (!InputChecker.numericCheck(receivedMessage.getOpcSbtCd())) {
            MHH.debug("東西ＯＰＣ識別ＣＤの数字チェックエラー");
            return true;
        }

        // 更新種別
        if (!InputChecker.numericCheck(receivedMessage.getUpdKind())) {
            MHH.debug("更新種別の数字チェックエラー");
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 設定値チェック。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iopcSbtCd 東西OPC識別CD
     * @param iupdKind 更新種別
     * @return TRUE:異常 FALSE:正常
     */
    private boolean setupChk(String iopcSbtCd, String iupdKind) {

        // 東西ＯＰＣ識別ＣＤ
        int intOpcSbtCd = Integer.valueOf(iopcSbtCd).intValue();
        if (!(intOpcSbtCd == OpsSbtCdConstants.EAST
                || intOpcSbtCd == OpsSbtCdConstants.WEST)) {
            MHH.debug("東西ＯＰＣ識別ＣＤの設定値チェックエラー");
            return true;
        }

        // 更新種別
        int intUpdKind = Integer.valueOf(iupdKind).intValue();
        if (!(intUpdKind == AlarmMaskUpdKindConstants.ADD
                || intUpdKind == AlarmMaskUpdKindConstants.UPDATE
                || intUpdKind == AlarmMaskUpdKindConstants.DELETE)) {
            MHH.debug("更新種別の設定値チェックエラー");
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 関連チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param receivedMessage 警報マスク設定リクエスト電文
     * @return TRUE:異常 FALSE:正常
     * @throws SQLException  ＤＢアクセスに失敗した場合
     */
    private String relatedChk(BusinessComponentContext context,
            AlarmMaskSetupReqBO receivedMessage) throws SQLException {

        String chkRet = AlarmMaskResultConstants.NORMAL;

        // IV-V1-2-1 変更開始　String[]→SotiIdIdArrayBO, String[]→KeihoMskIdArrayBO
        // String[] sotiId = receivedMessage.getSotiId();
        // String[] keihoMskId = receivedMessage.getKeihoMskId();
        String[] sotiId = new String[receivedMessage.getSotiId().getSotiId().size()];
        for (int i = 0; i < receivedMessage.getSotiId().getSotiId().size(); i++) {
            sotiId[i] = receivedMessage.getSotiId().getSotiId().get(i);
        }
        String[] keihoMskId = new String[receivedMessage.getKeihoMskId().getkeihoMskId().size()];
        for (int i = 0; i < receivedMessage.getKeihoMskId().getkeihoMskId().size(); i++) {
            keihoMskId[i] = receivedMessage.getKeihoMskId().getkeihoMskId().get(i);
        }
        // IV-V1-2-1 変更終了　String[]→SotiIdIdArrayBO, String[]→KeihoMskIdArrayBO
        int intRepeatSotiId = NullValueConstants.INT_NULL;
        int intRepeatKeihoMskId = NullValueConstants.INT_NULL;

        switch (Integer.valueOf(receivedMessage.getUpdKind()).intValue()) {
            // 追加の場合
            case AlarmMaskUpdKindConstants.ADD:

                // 繰り返し回数（警報マスク設定ID）が入力されている場合
                if (InputChecker.necessityCheck(receivedMessage.getRepeatKeihoMskId())) {
                    MHH.debug("追加：繰り返し回数（警報マスク設定ID）の入力不可エラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }
                // 警報マスク設定IDが入力されている場合
                if (!(keihoMskId == null || keihoMskId.length == 0)) {
                    MHH.debug("追加：警報マスク設定IDの入力不可エラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }
                // 作業開始日時・作業終了日時の入力チェック
                chkRet = sguJisiYMDChk(receivedMessage.getSguJisiSYMD(), receivedMessage.getSguJisiEYMD());
                if (!chkRet.equals(AlarmMaskResultConstants.NORMAL)) {
                    MHH.debug("追加：作業開始日時・作業終了日時の入力チェックエラー");
                    return chkRet;
                }
                // 繰り返し回数（監視装置ID）の入力チェック
                if (repeatChk(receivedMessage.getRepeatSotiId(), LENGTH_REPEATSOTIID)) {
                    MHH.debug("追加：繰り返し回数（監視装置ID）の入力チェックエラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }
                // 繰り返し回数（警報マスク設定ID）の値を数値に変換
                intRepeatSotiId = Integer.valueOf(receivedMessage.getRepeatSotiId()).intValue();
                // 繰り返し回数（監視装置ID）の件数チェック（１件以上であること）
                if (intRepeatSotiId < 1) {
                    MHH.debug("追加：繰り返し回数（監視装置ID）の件数チェックエラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }
                // 監視装置IDの入力チェック
                if (arrayRepeatChk(sotiId, intRepeatSotiId, LENGTH_SOTIID)) {
                    MHH.debug("追加：監視装置IDの入力チェックエラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }

                break;

                // 更新の場合
            case AlarmMaskUpdKindConstants.UPDATE:

                // 繰り返し回数（警報マスク設定ID）の入力チェック
                if (repeatChk(receivedMessage.getRepeatKeihoMskId(), LENGTH_REPEATKEIHOMSKID)) {
                    MHH.debug("更新：繰り返し回数（警報マスク設定ID）の入力チェックエラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }
                // 繰り返し回数（警報マスク設定ID）の値を数値に変換
                intRepeatKeihoMskId = Integer.valueOf(receivedMessage.getRepeatKeihoMskId()).intValue();
                // 繰り返し回数（警報マスク設定ID）が 1 以外の場合
                if (intRepeatKeihoMskId != 1) {
                    MHH.debug("更新：繰り返し回数（警報マスク設定ID）の１固定入力エラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }

                // 警報マスク設定IDの入力チェック
                if (arrayRepeatChk(keihoMskId, intRepeatKeihoMskId, LENGTH_KEIHOMSKID)) {
                    MHH.debug("更新：警報マスク設定IDの入力チェックエラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }

                // 作業開始日時・作業終了日時の入力チェック
                chkRet = sguJisiYMDChk(receivedMessage.getSguJisiSYMD(), receivedMessage.getSguJisiEYMD());
                if (!chkRet.equals(AlarmMaskResultConstants.NORMAL)) {
                    MHH.debug("更新：作業開始日時・作業終了日時の入力チェックエラー");
                    return chkRet;
                }

                // 繰り返し回数（監視装置ID）が入力されている場合
                if (InputChecker.necessityCheck(receivedMessage.getRepeatSotiId())) {
                    MHH.debug("更新：繰り返し回数（監視装置ID）の入力不可エラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }
                // 監視装置IDが入力されている場合
                if (!(sotiId == null || sotiId.length == 0)) {
                    MHH.debug("更新：監視装置IDの入力不可エラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }

                break;

                // 削除の場合
            case AlarmMaskUpdKindConstants.DELETE:

                // 繰り返し回数（警報マスク設定ID）の入力チェック
                if (repeatChk(receivedMessage.getRepeatKeihoMskId(), LENGTH_REPEATKEIHOMSKID)) {
                    MHH.debug("削除：繰り返し回数（警報マスク設定ID）の入力チェックエラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }
                // 繰り返し回数（警報マスク設定ID）の値を数値に変換
                intRepeatKeihoMskId = Integer.valueOf(receivedMessage.getRepeatKeihoMskId()).intValue();
                // 警報マスク設定IDの入力チェック
                if (arrayRepeatChk(keihoMskId, intRepeatKeihoMskId, LENGTH_KEIHOMSKID)) {
                    MHH.debug("削除：警報マスク設定IDの入力チェックエラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }

                // 作業開始日時が入力されている場合
                if (InputChecker.necessityCheck(receivedMessage.getSguJisiSYMD())) {
                    MHH.debug("削除：作業開始日時の入力不可エラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }
                // 作業終了日時が入力されている場合
                if (InputChecker.necessityCheck(receivedMessage.getSguJisiEYMD())) {
                    MHH.debug("削除：作業終了日時の入力不可エラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }

                // 繰り返し回数（監視装置ID）が入力されている場合
                if (InputChecker.necessityCheck(receivedMessage.getRepeatSotiId())) {
                    MHH.debug("削除：繰り返し回数（監視装置ID）の入力不可エラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }
                // 監視装置IDが入力されている場合
                if (!(sotiId == null || sotiId.length == 0)) {
                    MHH.debug("削除：監視装置IDの入力不可エラー");
                    return AlarmMaskResultConstants.PARAMERR;
                }

                break;

            default:
                return AlarmMaskResultConstants.PARAMERR;
        }

        return AlarmMaskResultConstants.NORMAL;
    }

    /**
     * <p>[概 要] 作業開始日時・作業終了日時チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param isguJisiSYMD 作業開始日時
     * @param isguJisiEYMD 作業終了日時
     * @return TRUE:異常 FALSE:正常
     */
    private String sguJisiYMDChk(String isguJisiSYMD, String isguJisiEYMD) {

        SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
        format.setLenient(false);

        // 作業開始日時が未入力チェック
        if (!InputChecker.necessityCheck(isguJisiSYMD)) {
            MHH.debug("作業開始日時の必須入力エラー");
            return AlarmMaskResultConstants.PARAMERR;
        }

        // 作業開始日時の桁数チェック
        if (isguJisiSYMD.length() != LENGTH_ISGUJISISYMD) {
            MHH.debug("作業開始日時の桁数異常エラー");
            return AlarmMaskResultConstants.PARAMERR;
        }

        // 作業開始日時の数字チェック
        if (!InputChecker.numericCheck(isguJisiSYMD)) {
            MHH.debug("作業開始日時の数字チェックエラー");
            return AlarmMaskResultConstants.PARAMERR;
        }

        // 作業開始日時の日時フォーマットチェック
        if (format.parse(isguJisiSYMD, new ParsePosition(0)) == null) {
            MHH.debug("作業開始日時のフォーマット解析エラー");
            return AlarmMaskResultConstants.PARAMERR;
        }

        // 作業終了日時が未入力チェック
        if (!InputChecker.necessityCheck(isguJisiEYMD)) {
            MHH.debug("作業終了日時の必須入力エラー");
            return AlarmMaskResultConstants.PARAMERR;
        }

        // 作業終了日時の桁数チェック
        if (isguJisiEYMD.length() != LENGTH_ISGUJISIEYMD) {
            MHH.debug("作業終了日時の桁数異常エラー");
            return AlarmMaskResultConstants.PARAMERR;
        }

        // 作業終了日時の数字チェック
        if (!InputChecker.numericCheck(isguJisiEYMD)) {
            MHH.debug("作業終了日時の数字チェックエラー");
            return AlarmMaskResultConstants.PARAMERR;
        }

        // 作業終了日時の日時フォーマットチェック
        if (format.parse(isguJisiEYMD, new ParsePosition(0)) == null) {
            MHH.debug("作業終了日時のフォーマット解析エラー");
            return AlarmMaskResultConstants.PARAMERR;
        }

        // 作業開始日時と作業終了日時の前後関係チェック
        if (isguJisiSYMD.compareTo(isguJisiEYMD) >= 0) {
            MHH.debug("作業開始日時と作業終了日時の関連性エラー");
            return AlarmMaskResultConstants.DATE_INCONSISTENCY;
        }

        // システム日時取得
        long lngDate = Long.valueOf(format.format(new Date())).longValue();
        // 作業終了日時の日付チェック
        if (Long.valueOf(isguJisiEYMD).longValue() - lngDate < 0) {
            MHH.debug("作業終了日時の日付エラー");
            return AlarmMaskResultConstants.DATE_INCONSISTENCY;
        }

        return AlarmMaskResultConstants.NORMAL;
    }

    /**
     * <p>[概 要] 繰り返し項目チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param stra 繰り返し回数
     * @param intRepeat 桁数
     * @return TRUE:異常 FALSE:正常
     */
    private boolean repeatChk(String stra, int intRepeat) {

        // 繰り返し回数が未入力チェック
        if (!InputChecker.necessityCheck(stra)) {
            MHH.debug("繰り返し回数の必須入力エラー");
            return true;
        }
        // 繰り返し回数の桁数チェック
        if (!InputChecker.lengthCheck(stra, intRepeat)) {
            MHH.debug("繰り返し回数の桁数エラー");
            return true;
        }
        // 繰り返し回数の数字チェック
        if (!InputChecker.numericCheck(stra)) {
            MHH.debug("繰り返し回数の数字チェックエラー");
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 配列の繰り返し項目チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param stra 配列
     * @param intRepeat 繰り返し回数
     * @param length 桁数
     * @return TRUE:異常 FALSE:正常
     */
    private boolean arrayRepeatChk(String[] stra, int intRepeat, int length) {

        // 配列の存在チェック
        if (stra == null) {
            MHH.debug("配列の必須入力エラー");
            return true;
        }
        // 繰り返し回数と配列のインデックスチェック
        if (intRepeat != stra.length) {
            MHH.debug("繰り返し回数と配列のインデックス不一致エラー");
            return true;
        }
        // 配列の未入力チェック
        for (int i = 0; i < intRepeat; i++) {
            if (!InputChecker.necessityCheck(stra[i])) {
                MHH.debug("配列(" + i + ")の必須入力エラー");
                return true;
            }
        }
        // 桁数チェック
        for (int i = 0; i < intRepeat; i++) {
            if (!InputChecker.lengthCheck(stra[i], length)) {
                MHH.debug("配列(" + i + ")の桁数エラー");
                return true;
            }
        }

        return false;
    }

    /**
     * <p>[概 要] 警報マスク設定応答電文の設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param errNo エラー番号
     */
    private void setAlarmMaskSetupReplyBO(BusinessComponentContext context, String errNo) {

        //警報マスク設定応答電文の設定
        AlarmMaskSetupReplyBO res
        = (AlarmMaskSetupReplyBO)context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
        // 処理結果
        res.setProcResult(errNo);
    }

    /**
     * <p>[概 要] ログの設定(LZ00108)。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     */
    // III-V1-5-1 変更行
    // private void setErrorLogHelperLZ00108(String userId, String primaryOpcSbtCd) {
    private void setErrorLogHelperLZ00108(String userId) {
        //ログの設定
        //III-V1-5-1 変更行
        //String[] messageValue = new String[]{"東西ＯＰＣ状態", "東西ＯＰＣ識別ＣＤ＝" + primaryOpcSbtCd};
        String[] messageValue = new String[]{"運用中サイト情報", "なし" };
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setUserId(userId);
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId("LZ00108");
        logHelper.setMessageValues(messageValue);
        logHelper.writeLog();
    }
}

/*
 * $Log: ManageSttnChkBC.java,v $
 * Revision 1.6  2017/06/27 05:08:06  h-lee
 * III-V1-5-1 UTバグ修正（1.不要インポート削除 )
 *
 */
