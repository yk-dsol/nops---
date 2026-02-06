package jp.co.ntt_f.ops.publishing.common.services.util;

import java.math.BigDecimal;
import java.sql.SQLException;
// CWK2-0023S後 追加行
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction.SevereDestructionManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 操作履歴登録を行うためのユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/12/01 CWK2-0023S後 対応。</p>
 *            2017/06/26 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 榎本 只広
 * @author 2006/12/01 上間 祐芳 CWK2-0023S後 イベント履歴修正
 * @author 2017/06/26 陳 ろ III-V1-5-1 変更
 */
public final class EditEventHistoryUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EditEventHistoryUtil.java,v 1.3 2017/06/26 10:38:45 chin Exp $";

    /**
     * ヒント句（ＳＥＬＥＣＴ）です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("EditEventHistoryUtil");

    /**
     * ブロック支店情報をコンテキストへ設定する際に指定するキーです
     */
    // CWK2-0023S後 修正開始
    //private static final String SITEN_OPSSBT_INFO = "SITEN_OPSSBT_INFO";
    public static final String SITEN_OPSSBT_INFO = "SITEN_OPSSBT_INFO";
    // CWK2-0023S後 修正終了

    // CWK2-0023S後 追加開始
    /**
     * 登録先をプライマリスキーマを振り分けた操作履歴登録パラメータをマップに格納するキー
     */
    public static final String SELECTIONEVENTHISTORY_PRIMARY_KEY = "SELECTIONEVENTHISTORY_PRIMARY_KEY";

    /**
     * 登録先をセカンダリスキーマを振り分けた操作履歴登録パラメータをマップに格納するキー
     */
    public static final String SELECTIONEVENTHISTORY_SECONDARY_KEY = "SELECTIONEVENTHISTORY_SECONDARY_KEY";

    /**
     * ブロック支店ＣＤに対応した東西ＯＰＣ識別ＣＤが取得できなかった場合のエラーコード
     */
    public static final int SITENOPSSBT_ERROR_CODE = -1;
    // CWK2-0023S後 追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EditEventHistoryUtil.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private EditEventHistoryUtil() {
    }

    /**
     * <p>[概 要] 操作履歴登録パラメータ・東西ＯＰＣ識別ＣＤを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param eventHistoryList 操作履歴登録パラメータ
     */
    public static void editOpssbtCd(List eventHistoryList) {

        // レコードが存在しない場合はそのまま返却する。
        if (eventHistoryList == null || eventHistoryList.isEmpty()) {
            return;
        }

        EventHistoryManageBO eventHistry = (EventHistoryManageBO)eventHistoryList.get(0);
        editOpssbtCd(eventHistry);
    }

    /**
     * <p>[概 要] 操作履歴登録パラメータ・東西ＯＰＣ識別ＣＤを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/26 III-V1-5-1 変更。</p>
     * @param eventHistry 操作履歴登録パラメータ
     */
    public static void editOpssbtCd(EventHistoryManageBO eventHistry) {

        // レコードが存在しない場合はそのまま返却する。
        if (eventHistry == null) {
            return;
        }

        // III-V1-5-1 削除開始
        //// 激甚運用中の場合
        //if (isSvreOpretion()) {

            //// プライマリの東西ＯＰＣ識別ＣＤ
            //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            //int entryOpssbtCd = dscProxy.getPrimaryOpcSbtCd();
            //eventHistry.setOpcSbtCd(entryOpssbtCd);
        //}
        // III-V1-5-1 削除終了

        if (MHH.isDebug()) {
            MHH.debug("↓東西ＯＰＣ識別ＣＤ編集後の操作履歴登録パラメータ");
            MHH.debug("" + eventHistry);
            MHH.debug("↑東西ＯＰＣ識別ＣＤ編集後の操作履歴登録パラメータ");
        }
    }

    /**
     * <p>[概 要] 操作履歴登録パラメータリストを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/26 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param eventHistoryList 操作履歴登録パラメータリスト
     * @param dblinkName DBLINK名
     */
    // III-V1-5-1 変更行
    //public static void editList(BusinessComponentContext context, List eventHistoryList) {
    public static void editList(BusinessComponentContext context, List eventHistoryList, String dblinkName) {

        // レコードが存在しない場合はそのまま返却する。
        if (eventHistoryList == null || eventHistoryList.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("操作履歴登録パラメータリストが存在しません。");
            }
            return;
        }
        // 対向センタ情報（ビル以下の情報）が存在すれば true、存在しなければ false
        if (((EventHistoryManageBO)eventHistoryList.get(0)).getBillId() == null) {
            if (MHH.isDebug()) {
                MHH.debug("↓ビル以下の情報が存在しないためそのまま返却します。");
                int i = 0;
                Iterator itr = eventHistoryList.iterator();
                while (itr.hasNext()) {
                    EventHistoryManageBO eventHistry = (EventHistoryManageBO)itr.next();
                    MHH.debug(++i + ":" + eventHistry.toString());
                }
                MHH.debug("↑ビル以下の情報が存在しないためそのまま返却します。");

            }
            return;
        }

        // III-V1-5-1 削除開始
        //// 通常運用中の場合
        //if (!isSvreOpretion()) {

            //// DBリンク名称を取得
            //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            //String dblinkName = dscProxy.getEastAndWestDbLinkName();
        // III-V1-5-1 削除終了

        Iterator itr = eventHistoryList.iterator();
        while (itr.hasNext()) {

            EventHistoryManageBO eventHistry = (EventHistoryManageBO)itr.next();
            // 登録先が対向サイトの場合にＤＢリンク名称を設定する。
            if (isEntryOpposite(context, eventHistry.getSitenCd())) {
                eventHistry.setDblinkNm(dblinkName);
            }
        }

        // CWK2-0023S後 削除開始
//        // 激甚運用中の場合
//        } else {
//
//            Iterator itr = eventHistoryList.iterator();
//            while (itr.hasNext()) {
//
//                EventHistoryManageBO eventHistry = (EventHistoryManageBO)itr.next();
//                // 登録先が対向サイトの場合に対象レコードを破棄する。
//                if (isEntryOpposite(context, eventHistry.getSitenCd())) {
//                    itr.remove();
//                }
//            }
        // CWK2-0023S後 削除終了
        // III-V1-5-1 削除行
        //}

        if (MHH.isDebug()) {
            MHH.debug("↓編集後の操作履歴登録パラメータリスト");
            int i = 0;
            // III-V1-5-1 変更行
            //Iterator itr = eventHistoryList.iterator();
            itr = eventHistoryList.iterator();
            while (itr.hasNext()) {
                EventHistoryManageBO eventHistry = (EventHistoryManageBO)itr.next();
                MHH.debug(++i + ":" + eventHistry.toString());
            }
            MHH.debug("↑編集後の操作履歴登録パラメータリスト");
        }

    }

    /**
     * <p>[概 要] ブロック支店東西ＯＰＣ識別ＣＤ情報を取得しコンテキストに格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn コネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public static void putSitenOpssbtInfo(
            BusinessComponentContext context, DBConnection conn) throws BusinessComponentException {

        context.put(SITEN_OPSSBT_INFO, getSitenOpssbtInfo(conn));
    }

    /**
     * <p>[概 要] ブロック支店東西ＯＰＣ識別ＣＤ情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @return ブロック支店東西ＯＰＣ識別ＣＤ情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private static Map getSitenOpssbtInfo(DBConnection conn) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("ブロック支店東西ＯＰＣ識別ＣＤ情報を取得します。");
        }
        Map sitenInfo = new HashMap();

        SelectClause selClause = new SelectClause();
        WhereClause whereClause = new WhereClause();
        HintClause hintClause = new HintClause();

        selClause.clear();
        whereClause.clear();
        hintClause.clear();

        selClause.column("A_SITEN_CD");
        selClause.column("A_OPSSBT_CD");
        whereClause.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        hintClause.setComment(HINT_SEL);

        Collection collection;

        try {
            collection = SimpleSQLExecuter.select(
                conn, "E_SITEN", selClause, whereClause, hintClause);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        Iterator itr = collection.iterator();

        Map data;
        int sitenCd;
        int opssbtCd;

        // ブロック支店ＣＤをキーに東西ＯＰＣ識別ＣＤをセットする。
        while (itr.hasNext()) {
            data = (Map)itr.next();
            sitenCd = ((BigDecimal)data.get("A_SITEN_CD")).intValue();
            opssbtCd = ((BigDecimal)data.get("A_OPSSBT_CD")).intValue();
            sitenInfo.put(sitenCd + "", opssbtCd + "");
        }

        if (MHH.isDebug()) {
            MHH.debug("ブロック支店東西ＯＰＣ識別ＣＤ情報の取得結果：" + sitenInfo);
        }
        return sitenInfo;
    }

    /**
     * <p>[概 要] 操作履歴登録時の激甚運用中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚運用中なら true、そうでなければ false
     */
    public static boolean isSvreOpretion() {
        SevereDestructionManager manager = SevereDestructionManager.getInstance();
        int gekijinFlg = manager.getGekijinFlg();
        if (gekijinFlg == GekijinFlgConstants.SEVERE_OPERATION) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 操作履歴登録時の登録先が対向サイトかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/26 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param sitenCd ブロック支店ＣＤ
     * @return 登録先が対向サイトなら true、そうでなければ false
     */
    private static boolean isEntryOpposite(BusinessComponentContext context, int sitenCd) {

        // コンテキストよりブロック支店東西ＯＰＣ識別ＣＤ情報を取得
        Map sitenOpssbtInfo = (Map)context.get(SITEN_OPSSBT_INFO);

        // III-V1-5-1 変更開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //int entryOpssbtCd = dscProxy.getPrimaryOpcSbtCd();
        // リクエストの東西OPC識別CDを取得
        int entryOpssbtCd = ((Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY)).intValue();
        // III-V1-5-1 変更終了
        int sitenOpssbt = Integer.parseInt((String)sitenOpssbtInfo.get(sitenCd + ""));

        return entryOpssbtCd != sitenOpssbt;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤに対応した東西ＯＰＣ識別ＣＤを返す。</p>
     * <p>[詳 細] このメソッドを実行する前に必ずEditEventHistoryUtil.putSitenOpssbtInfo()メソッドを呼ぶ必要があります。</p>
     * <p>[履 歴] CWK2-0023S後対応により追加。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param sitenCd ブロック支店ＣＤ
     * @return ブロック支店ＣＤに対応した東西ＯＰＣ識別ＣＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public static int getSitenOpssbt(BusinessComponentContext context, int sitenCd) throws BusinessComponentException {
        // コンテキストよりブロック支店東西ＯＰＣ識別ＣＤ情報を取得
        Map sitenOpssbtInfo = (Map) context.get(SITEN_OPSSBT_INFO);

        // putSitenOpssbtInfo()をトランザクションで一回も呼び出していない場合
        if (sitenOpssbtInfo == null) {
            if (MHH.isDebug()) {
                MHH.debug("ERROR：本メソッドを実行する前にあらかじめEditEventHistoryUtil.putSitenOpssbtInfo()を実行する必要があります。");
            }
            return SITENOPSSBT_ERROR_CODE;
        }
        String sitenopssbt = (String) sitenOpssbtInfo.get(String.valueOf(sitenCd));
        if (sitenopssbt == null) {
            if (MHH.isDebug()) {
                MHH.debug("ERROR：支店コードに対応した東西ＯＰＣ識別ＣＤが存在しません。");
            }
            return SITENOPSSBT_ERROR_CODE;
        }
        return Integer.parseInt(sitenopssbt);
    }

    /**
     * <p>[概 要] 操作履歴登録パラメータのリストを登録先（プライマリ・セカンダリ）毎に振り分けます</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] CWK2-0023S後対応により追加。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param eventHistoryList ビル単位の操作履歴登録パラメータのリスト
     * @return 登録先（プライマリ・セカンダリ）を振り分けたリストを格納したマップ
     * @throws BusinessComponentException　 業務ロジック実行に失敗した場合
     */
    public static Map selectionEventHistoryList(BusinessComponentContext context, List eventHistoryList) throws BusinessComponentException {
        Map selectionEventHistoryMap = new HashMap();
        List primaryList = new ArrayList();
        List secondaryList = new ArrayList();
        EventHistoryManageBO eventHistory = null;

        // プライマリ東西ＯＰＣ識別ＣＤ を取得。
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        Iterator itr = eventHistoryList.iterator();
        int sitenOpssbt = 0;
        while (itr.hasNext()) {
            // 順次操作履歴登録パラメータのリストを取得
            eventHistory = (EventHistoryManageBO) itr.next();
            // ブロック支店ＣＤに対応した東西ＯＰＣ識別ＣＤを取得
            sitenOpssbt = getSitenOpssbt(context, eventHistory.getSitenCd());

            if (dscProxy.getPrimaryOpcSbtCd() == sitenOpssbt) {

                // プライマリ登録対象の操作履歴登録パラメータへ配信SVからみてプライマリ東西ＯＰＣ識別ＣＤを設定
                eventHistory.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());

                // プライマリスキーマ用のリストへ追加
                primaryList.add(eventHistory);
            } else if (dscProxy.getSecondaryOpcSbtCd() == sitenOpssbt) {

                // セカンダリ登録対象の操作履歴登録パラメータへ配信SVからみてセカンダリ東西ＯＰＣ識別ＣＤを設定
                eventHistory.setOpcSbtCd(dscProxy.getSecondaryOpcSbtCd());

                // セカンダリスキーマ用のリストへ追加
                secondaryList.add(eventHistory);
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERROR：ブロック支店CDに対応した東西ＯＰＣ識別ＣＤの取得失敗");
                }
                return new HashMap();
            }
        }
        selectionEventHistoryMap.put(SELECTIONEVENTHISTORY_PRIMARY_KEY, primaryList);
        selectionEventHistoryMap.put(SELECTIONEVENTHISTORY_SECONDARY_KEY, secondaryList);
        return selectionEventHistoryMap;
    }

}

/*
 * $Log: EditEventHistoryUtil.java,v $
 * Revision 1.3  2017/06/26 10:38:45  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元、⑤修正入り)
 *
 */