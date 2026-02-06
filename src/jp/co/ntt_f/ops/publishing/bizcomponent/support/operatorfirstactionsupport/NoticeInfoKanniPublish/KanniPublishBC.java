package jp.co.ntt_f.ops.publishing.bizcomponent.support.operatorfirstactionsupport.NoticeInfoKanniPublish;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.KanniThrhldNoticeKindConstants;
import jp.co.ntt_f.ops.common.constants.KanninStsCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.common.KanniThrhldPublishBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易しきい値値配信処理を実行します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/19 v3_2-35 新規
 *            2008/04/01 CW32-0418SI 修正
 *            2008/04/23 CW32-0489SI 修正</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/19 宮澤 宇寛 初版
 * @author 2008/04/01 宮澤 宇寛 CW32-0418SI 修正
 * @author 2008/04/23 山田 直樹 CW32-0489SI 修正
 */
public final class KanniPublishBC extends AbstractJudgePublishTermBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniPublishBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(KanniPublishBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム・簡易しきい値配信機能";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "M0501";

    /**
     * イベント操作登録情報へ登録するユーザIDの定数です。
     */
    private static final String USER_ID = "システム自動";

    /**
     * イベント操作登録情報へ登録する個人ユーザIDの定数です。
     */
    private static final String PERSONAL_USER_ID = "システム自動";

    /**
     * イベント操作登録情報へ登録する個人氏名（漢字）の定数です。
     */
    private static final String USER_NM = "システム自動";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = "INDEX(KANNI E_KANNI_THRHLD_P) <ks:KanniPublishBC.java:upd>";
    /**
     * 更新するテーブルです。
     */
    private static final String UPD_TABLE = "E_KANNI_THRHLD";

    /**
     * カラム（レコード更新日時）です。
     */
    private static final String REC_TIMESTAMP = "A_REC_TIMESTAMP";

    /**
     * カラム（レコード更新者）です。
     */
    private static final String REC_UPDATE_ID = "A_REC_UPDATE_ID";

    /**
     * カラム（簡易しきい値ステータスコード）です。
     */
    private static final String KANNIN_STS_CD = "A_KANNIN_STS_CD";

    /**
     * カラム（簡易しきい値管理ID）です。
     */
    private static final String KANNI_SHIKII_ID = "A_KANNI_SHIKII_ID";

    // CW32-0489SI 追加開始
    /**
     * 監視装置名称（共有）の値が存在しない場合の設定値です。
     */
    private static final String SOTI_NM_NULL_CHG_STR = "？？？？？？？？？？？？？？？";

    // CW32-0489SI 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public KanniPublishBC(BusinessComponentContext context) {
        super();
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
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 検索処理を実行するDAOオブジェクトです。
        AbstractSelectDAO dao = null;
        // 状態変化対象の警報情報を格納します。
        ArrayList targetList = null;

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始");
        }

        // コンテキストから警報情報電文のリストを取り出します。
        KanniThrhldPublishBO msg
            = (KanniThrhldPublishBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        //配信先決定処理のBO生成
        PublishingDecideInputBO publishDecideBo = new PublishingDecideInputBO();

        //配信先決定処理入力情報を設定する。
        String strHostIpAddress = getHostIpAddress();  //IPアドレス取得処理呼び出し
        publishDecideBo.setBillId(msg.getBillId()); //ビルＩＤ
        publishDecideBo.setTermGroupId(msg.getTermGroupId()); //端末グループＩＤ
        publishDecideBo.setKtermSbt(msg.getTermTuchi()); //通知端末種別ＣＤ
        publishDecideBo.setSenderIpAddress(strHostIpAddress); //自ホストＩＰアドレス
        publishDecideBo.setOpcSbtCd(msg.getOpcSbtCd()); //東西OPC識別

        if (MHH.isDebug()) {
            MHH.debug("配信先決定処理入力情報" + publishDecideBo.toString());
        }

        //以下の情報を入力パラメータとして、配信先端末決定処理（Ｓ）を呼び出す。
        ArrayList result = (ArrayList)publishingTermDecide(conn, publishDecideBo);

        //配信先端末リストが０件の場合
        if (result.isEmpty()) {

            if (MHH.isDebug()) {
                MHH.debug("配信先端末リストが０件のため当処理を終了する");
            }

            //当処理を終了する。
            return;
        }

        //SimpleSQLExecuterの前処理
        // 更新値
        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();

        // ヒント句の設定
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.clear();
        hintClauseUpd.setComment(HINT_UPD);

        //システム日時取得
        long sysDate = System.currentTimeMillis();

        updClause.clear();
        where.clear();

        //簡易しきい値・レコード更新日時
        updClause.timestampColumn(REC_TIMESTAMP).setSysdate();

        //レコード更新者
        updClause.stringColumn(REC_UPDATE_ID).setValue(FUNCTION_ID);

        // 検索条件
        //簡易しきい値管理ID
        where.longColumn(KANNI_SHIKII_ID).equal(msg.getKanniShikiiId());

        int ret = 0;
        //配信先端末リストが１件以上の場合
        //簡易しきい値通知配信要求電文の簡易しきい値通知種別が０（終了通知）の場合
        if (msg.getKanniThrhldNoticeKind() == KanniThrhldNoticeKindConstants.END_NOTICE) {

            // CW32-0489SI 変更開始
            ////簡易しきい値ステータスコード:4（終了通知済）
            //updClause.intColumn(KANNIN_STS_CD).setValue
            //    (KanninStsCdConstants.END_NOTICE_ALARM_CONFIRM);

            // 簡易しきい値通知配信要求電文の監視装置が無効な装置であった場合
            if (msg.getSotNm1().equals(SOTI_NM_NULL_CHG_STR)) {
                // 簡易しきい値ステータスコード:7(終了済(対象装置なし))
                updClause.intColumn(KANNIN_STS_CD).setValue
                (KanninStsCdConstants.END_CONFIRM_NO_TARGET_EQUIP);
            } else {
                // 簡易しきい値ステータスコード:4（終了通知済）
                updClause.intColumn(KANNIN_STS_CD).setValue
                (KanninStsCdConstants.END_NOTICE_ALARM_CONFIRM);
            }
            // CW32-0489SI 変更終了

            if (MHH.isDebug()) {
                MHH.debug("簡易しきい値ステータスコード:"
                        + "[" + KanninStsCdConstants.END_NOTICE_ALARM_CONFIRM + "]を設定");
            }

        //簡易しきい値通知配信要求電文の簡易しきい値通知種別が１（逸脱通知）の場合
        } else if (msg.getKanniThrhldNoticeKind() == KanniThrhldNoticeKindConstants.DVAT_NOTICE) {

            //簡易しきい値ステータスコード:2（逸脱通知済）
            updClause.intColumn(KANNIN_STS_CD).setValue
                (KanninStsCdConstants.DEVIATED_NOTICE_ALARM_CONFIRM);

            if (MHH.isDebug()) {
                MHH.debug("簡易しきい値ステータスコード:"
                        + "[" + KanninStsCdConstants.DEVIATED_NOTICE_ALARM_CONFIRM + "]を設定");
            }
        }

        //更新結果件数
        int retUpd = 0;
        try {

            //簡易しきい値監視設備の簡易しきい値ステータスコードを２（逸脱通知済）に更新する。
            retUpd = SimpleSQLExecuter.updateWait(conn, UPD_TABLE, updClause, where, hintClauseUpd);

            if (MHH.isDebug()) {
                MHH.debug("簡易しきい値ステータスコード 更新件数[" + retUpd + "]");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        List eventHistoryList = new ArrayList();
        //配信先端末リストの件数分以下の処理を行う。
        for (int i = 0; i < result.size(); i++) {

            //イベント操作登録情報生成
            EventHistoryManageBO eventBo = new EventHistoryManageBO();
            //配信先端末情報生成
            PublishingTerminalBO publishTermBo = (PublishingTerminalBO)result.get(i);

            //イベント操作履歴登録情報にイベント履歴の登録内容を設定する。
            eventBo.setMessageId
                (KanniThrhldPublishBO.PUBLISHING_MESSAGE_ID);      //電文ID
            eventBo.setOpcSbtCd(msg.getOpcSbtCd());                //東西OPC識別CD
            eventBo.setUserId(USER_ID);                            //ユーザID
            eventBo.setPersonalUserId(PERSONAL_USER_ID);           //個人ユーザID
            eventBo.setPersonalUserName(USER_NM);                  //個人氏名（漢字）
            eventBo.setTermId(publishTermBo.getTermId());          //端末管理ID

            //CW32-0418SI 変更開始
            //eventBo.setUserKbnCd(publishTermBo.getKtermSbt());     //監視端末種別CD
            eventBo.setUserKbnCd(publishTermBo.getUserKbnCd());     //ユーザ区分CD
            //CW32-0418SI 変更終了

            eventBo.setSenderFunctionId(FUNCTION_ID);              //送信元機能ID
            eventBo.setSenderFunctionName(FUNCTION_NAME);          //送信元機能名

            //CW32-0418SI 変更開始
            //eventBo.setSenderIpAddress(strHostIpAddress);          //自ホストIPアドレス
            eventBo.setSenderIpAddress
            (publishTermBo.getTermIpAddress());                //監視端末ＩＰアドレス
            //CW32-0418SI 変更終了

            eventBo.setItemNumId
                (EventHistoryManageBO.ITEMNUMID_OTHER);            //項番ID
            eventBo.setEigyoCd(msg.getEigyoCd());                  //県域支店ＣＤ
            eventBo.setScCd(msg.getScCd());                        //サービスセンタＣＤ
            eventBo.setBillId(msg.getBillId());                    //ビルＩＤ
            eventBo.setSotiId(msg.getSotiId());                    //監視装置ＩＤ
            eventBo.setSisnkaiBiCd(msg.getBillSisnkaiCd());        //資産管理会社ＣＤ（ビル）
            eventBo.setSisnkaiSotaCd(msg.getSotiSisnkaiCd());      //資産管理会社ＣＤ（装置）
            eventBo.setEventContentsValues(new String[]
                {msg.getKanniShikiiNm()});                         //内容置換文字列
            eventHistoryList.add(eventBo);
        }

        if (MHH.isDebug()) {
            MHH.debug("イベント操作登録情報[" + eventHistoryList.toString() + "]");
        }

        //イベント登録処理実行
        EventHistoryUtil.addEventHistory(eventHistoryList);

        //電文配信処理実施
        publishSendMessage(msg, result);

    }

    /**
     * <p>[概 要] 電文配信処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg 簡易しきい値配信電文
     * @param result 配信先端末リスト
     * @throws EscapeBusinessComponentException 配信結果0件の場合
     */
    private void publishSendMessage(KanniThrhldPublishBO msg, ArrayList result)
                                      throws EscapeBusinessComponentException  {
        //簡易しきい値配信要求電文(設定元)
        PublishingTerminalBO publishTermBo = (PublishingTerminalBO)result.get(0);

        //簡易しきい値配信電文設定(設定先)
        KanniThrhldPublishBO kanniThrhldPublishBo = new KanniThrhldPublishBO();
        String strHostIpAddress = getHostIpAddress();

        //簡易しきい値配信要求電文の件数分設定する
        kanniThrhldPublishBo.setMessageId
            (KanniThrhldPublishBO.PUBLISHING_MESSAGE_ID);               //電文ＩＤ
        kanniThrhldPublishBo.setOpcSbtCd(msg.getOpcSbtCd());            //東西ＯＰＣ識別ＣＤ
        kanniThrhldPublishBo.setSenderFunctionId(FUNCTION_ID);          //送信元機能ＩＤ
        kanniThrhldPublishBo.setSenderFunctionName(FUNCTION_NAME);      //送信元機能名
        kanniThrhldPublishBo.setSenderIpAddress(strHostIpAddress);      //自ホストＩＰアドレス
        kanniThrhldPublishBo.setKanniShikiiId(msg.getKanniShikiiId());  //簡易しきい値管理ＩＤ
        kanniThrhldPublishBo.setKanniShikiiNm(msg.getKanniShikiiNm());  //簡易しきい値名称
        kanniThrhldPublishBo.setNoticeDate(msg.getNoticeDate());        //通知日時
        kanniThrhldPublishBo.setRenrakuNm(msg.getRenrakuNm());          //連絡先
        kanniThrhldPublishBo.setTuchiNm(msg.getTuchiNm());              //通知内容
        kanniThrhldPublishBo.setTermGroupId(msg.getTermGroupId());      //端末グループＩＤ
        kanniThrhldPublishBo.setEigyoCd(msg.getEigyoCd());              //県域支店ＣＤ
        kanniThrhldPublishBo.setEigyoNm(msg.getEigyoNm());              //県域支店名称
        kanniThrhldPublishBo.setScCd(msg.getScCd());                    //サービスセンタＣＤ
        kanniThrhldPublishBo.setScNm(msg.getScNm());                    //サービスセンタ名称
        kanniThrhldPublishBo.setBillId(msg.getBillId());                //ビルＩＤ
        kanniThrhldPublishBo.setBillNm(msg.getBillNm());                //ビル名称
        kanniThrhldPublishBo.setBillKnm(msg.getBillKnm());              //ビル読み仮名称
        kanniThrhldPublishBo.setBillRank(msg.getBillRank());            //ビルランク記号
        kanniThrhldPublishBo.setBillSisnkaiCd(msg.getBillSisnkaiCd());  //ビル資産管理会社CD
        kanniThrhldPublishBo.setBillSisnkaiNm(msg.getBillSisnkaiNm());  //ビル資産管理会社名称
        kanniThrhldPublishBo.setBillTokuiInfoUmu
            (msg.getBillTokuiInfoUmu());                                //ビル特異情報有無
        kanniThrhldPublishBo.setEnterSts(msg.getEnterSts());            //入局状態
        kanniThrhldPublishBo.setFloorCd(msg.getFloorCd());              //設置フロアＣＤ
        kanniThrhldPublishBo.setFloorNm(msg.getFloorNm());              //設置フロア名称
        kanniThrhldPublishBo.setSotiId(msg.getSotiId());                //監視装置ID
        kanniThrhldPublishBo.setKikiCd(msg.getKikiCd());                //機器品名ＣＤ
        kanniThrhldPublishBo.setSotNm1(msg.getSotNm1());                //監視装置名称（共有）
        kanniThrhldPublishBo.setSotNm2(msg.getSotNm2());                //監視装置名称（個別）
        kanniThrhldPublishBo.setGoki(msg.getGoki());                    //号器
        kanniThrhldPublishBo.setSotiSisnkaiCd(msg.getSotiSisnkaiCd());  //装置資産管理会社CD
        kanniThrhldPublishBo.setSotiSisnkaiNm(msg.getSotiSisnkaiNm());  //装置資産管理会社名称
        kanniThrhldPublishBo.setSotiTokuiInfoUmu
            (msg.getSotiTokuiInfoUmu());                                //装置特異情報有無
        kanniThrhldPublishBo.setSisnjgshCd(msg.getSisnjgshCd());        //資産管理事業所ＣＤ
        kanniThrhldPublishBo.setReTestSts(msg.getReTestSts());          //ＲＥ試験状態
        kanniThrhldPublishBo.setSotiTestSts(msg.getSotiTestSts());      //装置試験状態
        kanniThrhldPublishBo.setKeisokuCd(msg.getKeisokuCd());          //計測内容ＣＤ
        kanniThrhldPublishBo.setKeisokuNm(msg.getKeisokuNm());          //計測内容名称
        kanniThrhldPublishBo.setItsudatsuFlg(msg.getItsudatsuFlg());    //逸脱フラグ
        kanniThrhldPublishBo.setKyokusei(msg.getKyokusei());            //極性
        kanniThrhldPublishBo.setKeisoku(msg.getKeisoku());              //計測値
        kanniThrhldPublishBo.setKeisokutaniCd(msg.getKeisokutaniCd());  //計測単位ＣＤ
        kanniThrhldPublishBo.setKeisokutaniNm(msg.getKeisokutaniNm());  //計測単位名称
        kanniThrhldPublishBo.setEndYtiTime(msg.getEndYtiTime());        //終了予定日時
        kanniThrhldPublishBo.setTermTuchi(msg.getTermTuchi());          //通知端末種別ＣＤ
        kanniThrhldPublishBo.setKanniKubun(msg.getKanniKubun());        //簡易しきい値指定区分
        kanniThrhldPublishBo.setKanniUpValue(msg.getKanniUpValue());    //簡易しきい値上限値
        kanniThrhldPublishBo.setKanniDownValue
            (msg.getKanniDownValue());                                  //簡易しきい値下限値
        kanniThrhldPublishBo.setKanninUpKeizoku
            (msg.getKanninUpKeizoku());                                 //上限逸脱継続時間
        kanniThrhldPublishBo.setKanninDownKeizoku
            (msg.getKanninDownKeizoku());                               //下限逸脱継続時間
        kanniThrhldPublishBo.setKanniThrhldNoticeKind
            (msg.getKanniThrhldNoticeKind());                           //簡易しきい値通知種別

        if (MHH.isDebug()) {
            MHH.debug("簡易しきい値配信電文[" + kanniThrhldPublishBo.toString() + "]");
        }

        //配信成功数フラグ
        int deliverdCount = 0;

        //配信先端末リストの件数分以下の処理を行う。
        for (int i = 0; i < result.size(); i++) {

            //配信先端末リストから１件分の配信先端末情報を取得する。
            PublishingTerminalBO publishTermInfo = (PublishingTerminalBO)result.get(i);

            //簡易しきい値配信電文のクライアントＩＤに配信先端末情報の端末管理ＩＤを設定する。
            kanniThrhldPublishBo.setClientId(publishTermInfo.getTermId());

            try {
                // 配信実行
                sendSpecificTerminal(publishTermInfo.getTermId(), kanniThrhldPublishBo);

                // 配信成功数更新
                deliverdCount++;

                if (MHH.isDebug()) {
                    MHH.debug("[" + kanniThrhldPublishBo.getClientId() + "] への配信に成功しました。");
                }

            } catch (EscapeBusinessComponentException e) {
            //異常終了の場合
                continue;
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("配信成功回数⇒" + deliverdCount + "回");
        }

        //配信成功数フラグが０の場合
        if (deliverdCount == 0) {

            //例外を呼び元にスルーする。
            throw new EscapeBusinessComponentException();
        }

        //当処理を終了する。
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
        }
    }
}
/*
 * $Log: KanniPublishBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
