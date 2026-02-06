package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.GykknsFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmMeasBO;
import jp.co.ntt_f.ops.message.cs.common.CommonAlarmDetailBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
// CWK2-0009PT2 行追加
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
// CWK2-0257PT2 行追加
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;

/**
 * <p>[概 要] 端末配信機能抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/5/2 CWK2-0204SI4 対応。
 *            2006/5/15 CWK2-0294SI4 対応。
 *            2006/5/23 CWK2-0009PT2 対応。
 *            2006/7/3 CWK2-0257PT2 対応。
 *            2007/2/6 CW22-7013 SIバグ修正
 *            2007/3/30 CW22-0201 SIバグ修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/5/2 戸谷 孝太郎 CWK2-0204SI4 バグ修正
 * @author 2006/5/15 西田 淳 CWK2-0294SI4 バグ修正
 * @author 2006/5/23 戸谷 孝太郎 CWK2-0009PT2 バグ修正
 * @author 2006/7/3 戸谷 孝太郎 CWK2-0257PT2 バグ修正
 * @author 2007/2/6 山田 直樹 CW22-7013 SIバグ修正
 * @author 2007/3/30 山田 直樹 CW22-0201 SIバグ修正
 * @see AbstractPublishingCommunicationBC
 */
public abstract class AbstractTermPublishingBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractTermPublishingBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AbstractTermPublishingBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末配信機能抽象クラス";

    /**
     * コネクションです。
     */
    protected DBConnection conn;

    /**
     * 配信警報リストです。
     */
    private List publishDetailList = new ArrayList();

    /**
     * 共有警報リストです。
     */
    protected List commonDetailList = new ArrayList();

    /**
     * データが無い場合に出力する異常ログのメッセージ ID です。
     */
    protected static final String NOT_FOUND_DATA = "LZ00108";

    /**
     * サービスセンタエンティティのエンティティ名称です。
     */
    private static final String E_SC = "E_SC";

    /**
     * 時間しきい値履歴エンティティのエンティティ名称です。
     */
    private static final String E_TIME_SIKI = "E_TIME_SIKI";

    /**
     * 警報計測値履歴エンティティのエンティティ名称です。
     */
    private static final String E_KIKEISOKUR = "E_KIKEISOKUR";

    /**
     * 設定値識別エンティティのエンティティ名称です。
     */
    private static final String E_SETTEI_SBT = "E_SETTEI_SBT";

    /**
     * 警報履歴エンティティのエンティティ名称です。
     */
    private static final String E_KEIHOR = "E_KEIHOR";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "AbstractTermPublishingBC";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD =
            DBUtil.createUpdHintComment(PGNAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractTermPublishingBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 端末配信機能抽象クラスを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        // コネクションを取得
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 電文を解析
        TerminalBO termInfo = (TerminalBO)context.get(TerminalBO.TERM_INFO);
        AlarmBO alarm = (AlarmBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 電文単位の情報を検索パラメータに設定
        PublisherParameterBO param = setParamAlarmInfo(termInfo, alarm);

        // 警報電文の配信有無チェック
        if (!checkAlarm(param)) {
            return;
        }
        if (MHH.isDebug()) {
            MHH.debug("[配信][電文配信有無チェック]  " + param.getTermId());
        }

        // 警報リストを取得
        List detailList = alarm.getDetailList();

        // 警報単位の警報配信処理
        int detailCount = detailList.size();
        for (int i = 0; i < detailCount; i++) {
            if (MHH.isDebug()) {
                MHH.debug("処理対象警報情報（" + i + ")[" + termInfo.getTermId() + "] = "
                        + ((AlarmDetailBO)detailList.get(i)).toString());
            }
            editDetail(param, (AlarmDetailBO)detailList.get(i));
        }

        if (MHH.isDebug()) {
            MHH.debug("配信警報数[" + termInfo.getTermId() + "] = " + publishDetailList.size());
        }


        // 電文IDを変更
        alarm.setMessageId(AlarmBO.MESSAGE_ID);

        // 警報電文を配信
        if (publishDetailList.size() > 0) {
            alarm.setDetailList(publishDetailList);
            if (MHH.isDebug()) {
                MHH.debug("警報電文[" + termInfo.getTermId() + "] = " + alarm.toString());
            }
            sendSpecificTerminal(termInfo.getTermId(), alarm);
        }

        // 共有警報電文を配信
        if (commonDetailList.size() > 0) {
            // 電文種別を設定
            alarm.setMessageKind(MessageKindConstants.COM_ALARM);

            alarm.setDetailList(commonDetailList);
            if (MHH.isDebug()) {
                MHH.debug("共有警報電文[" + termInfo.getTermId() + "] = " + alarm.toString());
            }
            sendSpecificTerminal(termInfo.getTermId(), alarm);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 警報電文情報を配信サーバ用検索パラメータに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termInfo 端末情報
     * @param alarm 警報電文
     * @return 配信サーバ用検索パラメータ
     */
    private PublisherParameterBO setParamAlarmInfo(TerminalBO termInfo, AlarmBO alarm) {

        PublisherParameterBO param = new PublisherParameterBO();

        param.setSitenCd(alarm.getSitenCd());
        param.setEigyoCd(alarm.getEigyoCd());
        param.setScCd(alarm.getScCd());
        param.setBillId(alarm.getBillId());

        param.setTermId(termInfo.getTermId());
        param.setTermSbt(termInfo.getTermSbt());
        param.setKtermSbt(termInfo.getKtermSbt());

        return param;
    }

    /**
     * <p>[概 要] 警報電文の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ格納クラス
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected abstract boolean checkAlarm(PublisherParameterBO param)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 警報単位の警報配信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @param detail 警報情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void editDetail(PublisherParameterBO param, AlarmDetailBO detail)
            throws BusinessComponentException {

        // 警報単位の警報情報を検索パラメータに設定
        param = setParamDetailInfo(param, detail);

        // 警報の配信有無チェック
        if (!checkDetail(param, detail)) {
            return;
        }

        if (MHH.isDebug()) {
            MHH.debug("[配信][詳細配信有無チェック]  " + param.getTermId());
        }

        // 監視警報区分をチェック
        if (param.getKeihouKbn() == NullValueConstants.INT_NULL) {
            if ((detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE
                    || detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_CHARGE
                    || detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
                    || detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE)
                    || detail.getKeihousbtCd() == KeihouSbtCdConstants.RE_TESTING) {
                publishDetailList.add(detail);
                return;

            } else {
                MHH.debug("[破棄][地気端子種別CDチェック] "
                        + param.getTermId() + "  "
                        + "detail = " + detail.toString());
                return;
            }
        }

        // 警報確認フラグを設定
        try {
            detail.setKeihoKakuninFlg(getKeihoKakuninFlg(param));

        } catch (BusinessComponentException bcEx) {
            writeFatalErrorLog(bcEx);
            detail.setKeihoKakuninFlg(KeihoKakuninFlgConstants.FLAG_OFF);
        }

        // 警報種別CDをチェック
        if (detail.getKeihousbtCd() == KeihouSbtCdConstants.ST
                && detail.getKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF
                && !(detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE
                        || detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_CHARGE
                        || detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
                        || detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE)
        ) {
            MHH.debug("[破棄][警報種別CDチェック（ST）] "
                    + param.getTermId() + "  "
                    + "detail = " + detail.toString());
            return;
        }

        // CWK2-0257PT2 修正開始
//        //多発警報マスク中フラグを設定
//        try {
//            detail.setManyMaskFlg(getManyMaskFlg(param));
//
//        } catch (BusinessComponentException bcEx) {
//            writeFatalErrorLog(bcEx);
//            detail.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
//        }
//
//        // 配信対象区分の更新が必要な端末で且つ、警報確認フラグが「確認」で且つ、
//        // 発生復旧フラグの値が「復旧」で且つ、多発警報マスク中の場合
//        if (getUpdateMikakuFlg()
//                && detail.getKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_ON
//                && detail.getHeHuFlg() == HeHuFlgConstants.RESTORATION
//                && detail.getManyMaskFlg() == ManyMaskFlgConstants.MANY_MASK) {
//
//            try {
//                // 発生警報IDの配信対象区分を更新
//                updateMikakuFlg(detail.getGenId());
//
//                // 復旧警報IDの配信対象区分を更新
//                updateMikakuFlg(detail.getRecvId());
//
//            } catch (BusinessComponentException bcEx) {
//                throw bcEx;
//            }
//        }

        // 多発警報設定が可能な警報種別である場合
        if (PublishingUtil.isPossibleChattering(detail.getKeihousbtCd())) {

            ChatteringInfoBO chattInfo = null;
            try {
                // 多発警報設定を検索
                chattInfo = getChatteringInfo(param);

                // 多発警報マスク中フラグを設定
                if (chattInfo != null && detail.getKhafuDt().after(chattInfo.getChattSetMdt())) {
                    detail.setManyMaskFlg(ManyMaskFlgConstants.MANY_MASK);

                } else {
                    detail.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
                }

            } catch (BusinessComponentException bcEx) {
                writeFatalErrorLog(bcEx);
                detail.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
            }


            // 配信対象区分の更新が必要な端末で且つ、警報確認フラグが「確認」で且つ、
            // 発生復旧フラグの値が「復旧」で且つ、多発警報マスク中の場合
            if (getUpdateMikakuFlg()
                    && detail.getKeihoKakuninFlg() == KeihoKakuninFlgConstants.FLAG_ON
                    && detail.getHeHuFlg() == HeHuFlgConstants.RESTORATION
                    && detail.getManyMaskFlg() == ManyMaskFlgConstants.MANY_MASK) {
                try {
                    if (!(chattInfo != null && detail.getGenId() == chattInfo.getGenId())) {
                        // 発生警報IDの配信対象区分を更新
                        updateMikakuFlg(detail.getGenId());
                    }

                    // 復旧警報IDの配信対象区分を更新
                    updateMikakuFlg(detail.getRecvId());

                } catch (BusinessComponentException bcEx) {
                    throw bcEx;
                }
            }
        }
        // CWK2-0257PT2 修正終了

        // 計測値を取得
        try {
            if (param.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {
                detail.setTimeThresholdList(getTimeThresholdList(param));

            } else {
                // 警報情報に計測値グループIDが設定されている場合
                if (detail.getKeisokuGid() != NullValueConstants.LONG_NULL) {
                    detail.setMeasList(getMeasList(param));
                    // CW22-7013 SI追加開始
                    if (detail.getMeasList().size() > 0) {
                        rplSikiVal(detail);
                    }
                    // CW22-7013 SI追加終了
                }
            }

        } catch (BusinessComponentException bcEx) {
            writeFatalErrorLog(bcEx);
        }

        publishDetailList.add(detail);
    }

    /**
     * <p>[概 要] 警報情報を配信サーバ用検索パラメータに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @param detail 警報情報
     * @return 配信サーバ用検索パラメータ
     */
    protected abstract PublisherParameterBO setParamDetailInfo(
            PublisherParameterBO param, AlarmDetailBO detail);

    /**
     * <p>[概 要] 警報電文の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ格納クラス
     * @param detail 警報情報
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected abstract boolean checkDetail(PublisherParameterBO param, AlarmDetailBO detail)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 警報確認フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ格納クラス
     * @return 警報情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected abstract int getKeihoKakuninFlg(PublisherParameterBO param)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 配信対象区分更新処理有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 配信対象区分更新処理有無フラグ
     */
    protected abstract boolean getUpdateMikakuFlg();

    /**
     * <p>[概 要] 時間しきい値履歴を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 警報情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private List getTimeThresholdList(PublisherParameterBO param)
            throws BusinessComponentException {

        ArrayList timeThresholdList = new ArrayList();
        SelectTimeSikiDAO selTimeSiki = new SelectTimeSikiDAO(FUNCTION_NAME, null);

        try {
            timeThresholdList = (ArrayList)selTimeSiki.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

//      CWK2-0053S後 修正開始
//      if (timeThresholdList.size() == 0) {
//          String serchKey = "keihoId=" + Long.toString(param.getKeihoId());
//          writeErrorLog(
//                  NOT_FOUND_DATA,
//                  new String[]{E_TIME_SIKI, serchKey},
//                  null);
//      }
        if (MHH.isDebug()) {
          MHH.debug("時間しきい値履歴データ件数=" + timeThresholdList.size() + ":" + param);
        }
//      CWK2-0053S後 修正終了


        return timeThresholdList;
    }

    /**
     * <p>[概 要] 警報計測値履歴を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 警報情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private List getMeasList(PublisherParameterBO param)
        throws BusinessComponentException {

        ArrayList measList = new ArrayList();
        SelectKiKeisokuRDAO selKiKeisokuR = new SelectKiKeisokuRDAO(FUNCTION_NAME, null);

        try {
            measList = (ArrayList)selKiKeisokuR.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (measList.size() == 0) {
            String tableName = E_KIKEISOKUR + " " + E_SETTEI_SBT;
            String serchKey = "keisokuGid=" + Long.toString(param.getKeisokuGid());
            writeErrorLog(
                    NOT_FOUND_DATA,
                    new String[]{tableName, serchKey},
                    null);
        }

        return measList;
    }

    /**
     * <p>[概 要] 計測値がデータ作成中か判定し、設定値識別CDを変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-7013 SI追加</p>
     * @param detail 警報情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    private void rplSikiVal(AlarmDetailBO detail) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("設定値識別CD変換処理開始");
        }

        AlarmMeasBO measInfo = null;
        ResultSetupStatSbtCdBO statSbtCdInfo = null;

        List list = new ArrayList();
        List statSbtCdList = new ArrayList();
        //CW22-0201 SI追加行
        List measList = new ArrayList();

        Iterator measItr = null;
        Iterator statSbtCdItr = null;

        //CW22-0201 SI追加行
        //計測値リストを取得する
        measList = detail.getMeasList();
        //設定値識別CDを取得する
        statSbtCdList = getSetupStatSbtCd(detail);

        //CW22-0201 SI変更開始
        //measItr = detail.getMeasList().iterator();
        //statSbtCdItr = statSbtCdList.iterator();

        //計測値の件数分、設定値識別CDを変換する
		//while (measItr.hasNext()) {
		//    measInfo = (AlarmMeasBO)measItr.next();
		//    statSbtCdInfo = (ResultSetupStatSbtCdBO)statSbtCdItr.next();
		//
		//    int setteiJyotai = statSbtCdInfo.getSetupStatSbtCd();
		//    int sikiCd = measInfo.getSetteisbtCd();
		//
		//    if (MHH.isDebug()) {
		//        MHH.debug("設定値状態識別BO   = [" + statSbtCdInfo.toString() + "]");
		//    }
		//
		//    //設定値識別CDを変換、格納する
		//    int setteiSikiCd = setteiJyotai * 100 + sikiCd;
		//    measInfo.setSetteisbtCd(setteiSikiCd);
		//
		//    if (MHH.isDebug()) {
		//        MHH.debug("設定値状態識別CD   = [" + setteiJyotai + "]");
		//        MHH.debug("設定値識別CD       = [" + sikiCd + "]");
		//        MHH.debug("変換後設定値識別CD = [" + measInfo.getSetteisbtCd() + "]");
		//    }
		//
		//    list.add(measInfo);
		//}

        //計測値の件数分、設定値識別CDを変換する
        for(int i = 0; i < measList.size(); i++ ) {
        	measInfo = (AlarmMeasBO)measList.get(i);
        	//設定値識別CDを設定
        	int sikiCd = measInfo.getSetteisbtCd();

        	for (int j = 0; j < statSbtCdList.size(); j++){
        		statSbtCdInfo = (ResultSetupStatSbtCdBO)statSbtCdList.get(j);
        		//設定値状態識別CDを設定
        		int setteiJyotai = statSbtCdInfo.getSetupStatSbtCd();
        		//計測値履歴IDが一致していた場合
        		if (measInfo.getKeisokuRid() == statSbtCdInfo.getKeisokuRid()) {
        			//設定値識別CDを変換、格納する。
        			int setteiSikiCd = setteiJyotai * 100 + sikiCd;
        			measInfo.setSetteisbtCd(setteiSikiCd);
        			if (MHH.isDebug()) {
        				        MHH.debug("設定値状態識別CD   = [" + setteiJyotai + "]");
        				        MHH.debug("設定値識別CD       = [" + sikiCd + "]");
        				        MHH.debug("変換後設定値識別CD = [" + measInfo.getSetteisbtCd() + "]");
        				    }
        			//リストに格納する。
        			list.add(measInfo);
        			break;
        		}
        	}
        }
        //CW22-0201 SI変更終了

        //再度リストに格納
        detail.setMeasList(list);

        if (MHH.isDebug()) {
            MHH.debug("設定値識別CD変換処理終了");
        }

    }


    /**
     * <p>[概 要] 設定値状態識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-7013 SI追加</p>
     * @param  detail 警報情報
     * @return resultList 設定状態識別CDリスト
     * @throws BusinessComponentException コンポーネント実行例外
     */
    private List getSetupStatSbtCd(AlarmDetailBO detail) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("設定値状態識別CD取得処理開始");
        }

        ArrayList statSbtList = new ArrayList();
        ISelectDataAccessObject selStatSbtCd;

        selStatSbtCd = new SelectSetupStatSbtCdDAO(FUNCTION_NAME, null);

        try {
            //設定値状態識別CDを検索
            statSbtList = (ArrayList)selStatSbtCd.select(conn, detail);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            MHH.debug("設定値状態識別CD取得処理終了");
        }

        return statSbtList;
    }

    /**
     * <p>[概 要] 監視警報種別、監視端子種別の監視設定を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 監視設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected boolean checkKeihoSbt(PublisherParameterBO param)
            throws BusinessComponentException {

        // 監視警報種別の監視設定をチェック
        int count = 0;
        SelectKansiKeihoSbtDAO selKansiKeihoSbt = new SelectKansiKeihoSbtDAO();

        try {
            count = ((Integer)(((ArrayList)selKansiKeihoSbt.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count > 0) {
            return true;

        } else {
            // 監視端子種別の監視設定をチェック
            return checkKidou(param);
        }
    }

    /**
     * <p>[概 要] 監視端子種別の監視設定を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 監視設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected boolean checkKidou(PublisherParameterBO param)
            throws BusinessComponentException {

        int count = 0;
        SelectKansiTikiSbtDAO selKidou = new SelectKansiTikiSbtDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)(((ArrayList)selKidou.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count > 0) {
            return true;

        }

        return false;
    }

    // CWK2-0257PT2 修正開始
//    /**
//     * <p>[概 要] 多発警報マスク中フラグを返します。</p>
//     * <p>[詳 細] 多発警報設定を検索し、多発警報マスク設定の有無を判断します。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param param 配信サーバ用検索パラメータ
//     * @return 警報リスト
//     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
//     */
//    private int getManyMaskFlg(PublisherParameterBO param)
//            throws BusinessComponentException {
//
//        // 多発警報設定をチェック
//        int count = 0;
//        SelectChatteringDAO selChattering = new SelectChatteringDAO(FUNCTION_NAME, null);
//
//        try {
//            count = ((Integer)(((ArrayList)selChattering.select(conn, param)).get(0))).intValue();
//
//        } catch (SQLException sqlEx) {
//            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
//        }
//
//        if (count > 0) {
//            return ManyMaskFlgConstants.MANY_MASK;
//
//        } else {
//            return ManyMaskFlgConstants.NOT_MANY_MASK;
//        }
//    }
    // CWK2-0257PT2 修正終了

    /**
     * <p>[概 要] 多発警報設定を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
   　* <p>[履 歴] CWK2-0257PT2 対応により追加。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 多発警報設定情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ChatteringInfoBO getChatteringInfo(PublisherParameterBO param)
            throws BusinessComponentException {

        ArrayList resultAl = null;
        SelectChatteringDAO selChattering = new SelectChatteringDAO(FUNCTION_NAME, null);

        try {
            resultAl = (ArrayList)selChattering.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (resultAl.size() > 0) {
            return (ChatteringInfoBO)resultAl.get(0);

        } else {
            return null;
        }
    }

    /**
     * <p>[概 要] 警報履歴の配信対象区分を更新します。</p>
     * <p>[詳 細] 多発警報設定を検索し、多発警報マスク設定の有無を判断します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoId 警報ID
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void updateMikakuFlg(long keihoId)
            throws BusinessComponentException {

        UpdateClause updClause = new UpdateClause();
        HintClause hintClauseUpd = new HintClause();
        WhereClause where = new WhereClause();

        updClause.clear();
        hintClauseUpd.clear();
        where.clear();
        hintClauseUpd.setComment(HINT_UPD);

        updClause.intColumn("A_MIKAKU_FLG").setValue(MikakuFlgConstants.CONFIRMED);
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(
                PublishingFunctionIdConstants.ALARM_PUBLISHER);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();

        where.longColumn("A_KEIHO_ID").equal(keihoId);

        int count = 0;

        try {
            count = SimpleSQLExecuter.update(conn, "E_KEIHOR", updClause, where, hintClauseUpd, false);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            MHH.debug("UPDATE A_MIKAKU_FLG COUNT=" + count);
        }

        if (count == 0) {
            writeErrorLog(NOT_FOUND_DATA, new String[]{E_KEIHOR, String.valueOf(keihoId)}, null);
        }
    }

    /**
     * <p>[概 要] 共有警報編集を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detail 警報情報
     * @return 共有警報情報
     */
    protected CommonAlarmDetailBO makeCommonDetail(AlarmDetailBO detail) {

        CommonAlarmDetailBO commonDetail = new CommonAlarmDetailBO();

        // CWK2-0294 SI4 修正開始
//        if (detail.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
//            commonDetail.setKeihoId(detail.getGenId());
//
//        } else if (detail.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
//            commonDetail.setKeihoId(detail.getRecvId());
//        }
        commonDetail.setKeihoId(detail.getGenId());
        // CWK2-0294 SI4 修正終了
        commonDetail.setHeHuFlg(detail.getHeHuFlg());
        commonDetail.setSotiId(detail.getSotiId());
        commonDetail.setSSisnkaiCd(detail.getSSisnkaiCd());
        commonDetail.setKeihousbtCd(detail.getKeihousbtCd());
        commonDetail.setTikitansisbtCd(detail.getTikitansisbtCd());
        commonDetail.setMbFlg(detail.getMbFlg());
        commonDetail.setKeihoSibtCd(detail.getKeihoSibtCd());
        commonDetail.setKeihoSistCd(detail.getKeihoSistCd());

        return commonDetail;
    }

    /**
     * <p>[概 要] 共有警報の配信処理有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detail 警報情報
     * @return 共有警報の配信が必要である場合はtrue、そうでない場合はfalse
     */
    protected boolean checkKyoyu(AlarmDetailBO detail) {

        return ((
                detail.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE
                || detail.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE
                || detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
                // CWK2-0009PT2 修正開始
                //|| detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE)
                || detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE
                || detail.getMbFlg() == MbFlgConstants.BKUPRE)
                // CWK2-0009PT2 修正終了
                && detail.getKeihoSistCd() != KeihoSistCdConstants.SOTI_COMM_ERROR
                && detail.getKeihoSistCd() != KeihoSistCdConstants.SNMP_COMM_ERROR
                // CWK2-0204SI4 修正開始
                //&& detail.getKeihoSistCd() != KeihoSistCdConstants.BKUPRE_COMM_ERROR
                // CWK2-0204SI4 修正終了
                && !(detail.getKeihoSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND
                        && detail.getKeihoSistCd() == KeihoSistCdConstants.MLU_COMM_ERROR));
    }

    /**
     * <p>[概 要] サービスセンタが業拡サービスセンタであるかどうかを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 業拡サービスセンタである場合はtrue、そうでない場合はfalse
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected boolean checkSc(PublisherParameterBO param)
            throws BusinessComponentException {

        // 業拡用監視フラグを取得
        ArrayList resultAl;
        SelectGykknsFlgDAO selGykknsFlg = new SelectGykknsFlgDAO(FUNCTION_NAME, null);

        try {
            resultAl = (ArrayList)selGykknsFlg.select(conn, param);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (resultAl.size() > 0) {
            int gykknsFlg = ((Integer)resultAl.get(0)).intValue();

            // 業拡サービスセンタである場合
            if (gykknsFlg == GykknsFlgConstants.FLAG_ON) {
                return true;
            }

        } else {
            writeErrorLog("LZ00108", new String[]{E_SC, "scCd=" + param.getScCd()}, null);
            throw new BusinessComponentException(null);
        }

        return false;
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId エラーメッセージID
     * @param e 例外
     * @param strList 置換文字列
     */
    protected void writeErrorLog(String messageId, String[] strList, Throwable e) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(strList);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 予期できないシステム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 例外
     */
    protected void writeFatalErrorLog(Exception e) {

        FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                getFunctionName(),
                null,
                new BusinessComponentException(e.getMessage(), e)
                );

        logHelper.writeLog();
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
 * $Log: AbstractTermPublishingBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */