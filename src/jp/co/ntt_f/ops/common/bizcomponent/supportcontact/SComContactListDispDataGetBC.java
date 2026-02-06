package jp.co.ntt_f.ops.common.bizcomponent.supportcontact;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.RenHaisnSbtConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofbill.CustContactListOfBillReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofbill.CustContactListOfBillResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofequip.CustContactListOfEquipReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofequip.CustContactListOfEquipResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.nttffecontactlist.NTTFFEContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.nttffecontactlist.NTTFFEContactListResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.CustContactListOfBillSophiaResBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.CustContactListOfEquipSophiaResBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.NTTFFEContactListSophiaResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応系連絡先一覧画面の連絡情報配信履歴情報を取得するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/03/17 CWK2-0099 SI3 SQL改善対応。</p>
 * <p>[履 歴] 2006/03/28 CWK2-0100 SI3 SQL改善対応。</p>
 * <p>[履 歴] 2006/05/01 CWK2-0217 SI4。</p>
 * <p>[履 歴] 2006/05/01 CWK2-0218 SI4。</p>
 * <p>[履 歴] 2006/05/01 CWK2-0219 SI4。</p>
 * <p>[履 歴] 2006/07/12 CWK2-0013 PT3, CWK2-0029 PT3。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 * @author 2006/3/17 中村 哲也 CWK2-0099 SI3 SQL改善
 * @author 2006/3/28 中村 哲也 CWK2-0100 SI3 SQL改善
 * @author 2006/5/1  森 美也子 CWK2-0217 SI4
 * @author 2006/5/1  森 美也子 CWK2-0218 SI4
 * @author 2006/5/1  森 美也子 CWK2-0219 SI4
 * @author 2006/7/12 山口 優   CWK2-0013 PT3
 * @author 2006/7/12 山口 優   CWK2-0029 PT3
 */
public class SComContactListDispDataGetBC extends AbstractOperationBusinessComponent {

    /**
     * 送信元機能名格納変数です。
     */
    private String frameNm = null;

    /**
     * 対応基本ID変数です。
     */
    private String taiouID = null;

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComContactListDispDataGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "対応系連絡先一覧情報配信履歴情報取得共通部品";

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
     * 日付フォーマット
     */
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm");

    /**
     * 日付フォーマット
     */
    Date date = null;

    /**
     * 画面名称(設備)。
     */
    private static final String FRAME_NM_EQUIP = "F020100";
    /**
     * 画面名称(ビル)。
     */
    private static final String FRAME_NM_BILL = "F020200";
    /**
     * 画面名称(NTT)。
     */
    private static final String FRAME_NM_NTT = "F020300";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "SComContactListDispDataGetBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    // CWK2-0099 追加開始
    /**
     * ヒント句 (SELECT COUNT) です。
     */
    private static final String HINT_SEL_COUNT =
            "INDEX(E_REN_HAISN_S E_REN_HAISN_S_N1) " + SComContactListDispDataGetBC.HINT_SEL;
    // CWK2-0099 追加終了

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComContactListDispDataGetBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComContactListDispDataGetBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 連絡情報配信履歴情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {
        // データコネクションを取得します。
        DBConnection conn = conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);
        // 電文リクエストオブジェクト取得します。
        CustContactListOfEquipReqBO reqBoE = null;
        CustContactListOfBillReqBO reqBoB = null;
        NTTFFEContactListReqBO reqBoN = null;

        // Sophia側からのレスポンスオブジェクトを取得します。
        CustContactListOfEquipResBO resBoE = null;
        CustContactListOfBillResBO resBoB = null;
        NTTFFEContactListResBO resBoN = null;

        // 検索結果保持リスト
        ArrayList lst = null;

        // 連絡･情報配信識別CD値を格納する配列です。
        int[] sikibetuTi = null;

        // 連絡先区分を格納する変数です。
        int renKubun = 0;

        // 結果セット組織位置を格納する変数です。
        int resultConst = 0;

        if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof CustContactListOfEquipReqBO) {
            // 電文からリクエストBOを取得します。お客様設備
            reqBoE = (CustContactListOfEquipReqBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // Sophia側からのレスポンスオブジェクトを取得します。
            resBoE = (CustContactListOfEquipResBO)componentContext.get(CustContactListOfEquipSophiaResBO.SOPHIA_RES_BO);

            // Sophia側結果セットを結果保持リストに格納します。
            lst = resBoE.getResult();

            // 電文リクエストオブジェクトから送信元機能名を取り出します。
            frameNm = reqBoE.getSenderFunctionId();
            // 対応基本IDを取得します。
            taiouID = reqBoE.getTaiouId();

        } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof CustContactListOfBillReqBO) {
            // 電文からリクエストBOを取得します。お客様ビル
            reqBoB = (CustContactListOfBillReqBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // Sophia側からのレスポンスオブジェクトを取得します。
            resBoB = (CustContactListOfBillResBO)componentContext.get(CustContactListOfBillSophiaResBO.SOPHIA_RES_BO);

            // Sophia側結果セットを結果保持リストに格納します。
            lst = resBoB.getResult();

            // 電文リクエストオブジェクトから送信元機能名を取り出します。
            frameNm = reqBoB.getSenderFunctionId();
            // 対応基本IDを取得します。
            taiouID = reqBoB.getTaiouId();

        } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof NTTFFEContactListReqBO) {
            // 電文からリクエストBOを取得します。NTTFFE
            reqBoN = (NTTFFEContactListReqBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // Sophia側からのレスポンスオブジェクトを取得します。
            resBoN = (NTTFFEContactListResBO)componentContext.get(NTTFFEContactListSophiaResBO.SOPHIA_RES_BO);

            // Sophia側結果セットを結果保持リストに格納します。
            lst = resBoN.getResult();

            // 電文リクエストオブジェクトから送信元機能名を取り出します。
            frameNm = reqBoN.getSenderFunctionId();
            // 対応基本IDを取得します。
            taiouID = reqBoN.getTaiouId();
        }

        try {
            // 対応基本IDがない場合は連絡情報配信情報を取得せずに終了
            // CWK2-0217 SI4、CWK2-0218 SI4、CWK2-0219 SI4 修正開始（コメントアウトを外す）
            if (taiouID == null) {

                ArrayList resltList = new ArrayList();

                for (int i = 0; lst.size() - 1 >= i; i++) {

                    HashMap record = null;
                    HashMap resltRecord = new HashMap();

                    for (int len = 0; 4 - 1 >= len; len++) {
                        resltRecord.put("A_RENRAKU_DT" + len, null);
                        // CWK2-0013 PT3, CWK2-0029 PT3 追加行
                        resltRecord.put("A_RENRAKU_KEKA_CD" + len, null);
                        resltRecord.put("A_RENRAKU_KEKA" + len, null);
                        resltRecord.put("A_RENRAKU_AITE_NM" + len, null);
                        resltRecord.put("A_RENRAKU_NAIYO" + len, null);
                        resltRecord.put("A_SOSHIN_CD" + len, null);
                        resltRecord.put("A_NG_YOUIN" + len, null);
                        resltRecord.put("A_AUTO_KBN_CD" + len, null);
                        resltRecord.put("A_SYUUHO_FLG" + len, null);
                    }

                    // Sophiaデータを取り出します。
                    record = (HashMap)lst.get(i);
                    // Sophia側取得データを格納します。
                    resltRecord.put("SOPHIA_DATA" + i, record);
                    // 対応基本IDを登録します。
                    resltRecord.put("A_TAIOU_ID", String.valueOf(taiouID));
                    // nops側取得データを格納します。
                    resltList.add(i, resltRecord);
                }

                if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof CustContactListOfEquipReqBO) {
                    // 電文レスポンスに結果を格納します。
                    resBoE.setResult(resltList);
                    // ヘッダ情報を格納したBOを取り出します。
                    SComContactHeaderGetResBO headInfoBO =
                        (SComContactHeaderGetResBO)componentContext.get(SComContactHeaderGetResBO.HEADER_INFO);
                    // ヘッダ情報を取り出します。
                    resBoE.setHeader(headInfoBO.getHeader());

                    // reqBoを最終RESPONSE_MESSAGEとして登録します。
                    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBoE);

                } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof CustContactListOfBillReqBO) {
                    // 電文レスポンスに結果を格納します。
                    resBoB.setResult(resltList);
                    // ヘッダ情報を格納したBOを取り出します。
                    SComContactHeaderGetResBO headInfoBO =
                        (SComContactHeaderGetResBO)componentContext.get(SComContactHeaderGetResBO.HEADER_INFO);
                    // ヘッダ情報を取り出します。
                    resBoB.setHeader(headInfoBO.getHeader());

                    // reqBoを最終RESPONSE_MESSAGEとして登録します。
                    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBoB);

                } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof NTTFFEContactListReqBO) {
                    // 電文レスポンスに結果を格納します。
                    resBoN.setResult(resltList);
                    // ヘッダ情報を格納したBOを取り出します。
                    SComContactHeaderGetResBO headInfoBO =
                        (SComContactHeaderGetResBO)componentContext.get(SComContactHeaderGetResBO.HEADER_INFO);
                    // ヘッダ情報を取り出します。
                    resBoN.setHeader(headInfoBO.getHeader());
                    // 結果セット組織位置を取り出します。
                    resultConst = resBoN.getResultConst();
                    // reqBoを最終RESPONSE_MESSAGEとして登録します。
                    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBoN);
                }

                return;
            }
            // CWK2-0217 SI4、CWK2-0218 SI4、CWK2-0219 SI4 修正終了（コメントアウトを外す）

            // 汎用コードマスタよりデータを取得します。
            Iterator it = null;
            HashMap map = null;
            HashMap mapMovementDiv = new HashMap();
            HashMap mapSendMeans = new HashMap();
            HashMap mapContactResult = new HashMap();

            // 自動／手動区分です。
            it = MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.MOVEMENT_DIV);
            while (it.hasNext()) {
                map = (HashMap)it.next();
                mapMovementDiv.put(map.get(MultipurpCodeManager.CODE_PROP),
                                   map.get(MultipurpCodeManager.CODE_PROP_NM));
            }
            // 送信手段です。
            it = MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.SEND_MEANS);
            while (it.hasNext()) {
                map = (HashMap)it.next();
                mapSendMeans.put(map.get(MultipurpCodeManager.CODE_PROP),
                                   map.get(MultipurpCodeManager.CODE_PROP_NM));
            }
            // 連絡結果です。
            it = MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.CONTACT_RESULT);
            while (it.hasNext()) {
                map = (HashMap)it.next();
                mapContactResult.put(map.get(MultipurpCodeManager.CODE_PROP),
                                   map.get(MultipurpCodeManager.CODE_PROP_NM));
            }

            // フレーム名称から共通DAO内の処理を決定します。
            // お客様連絡先一覧（設備/ビル）の場合です。
            if (frameNm.equals(FRAME_NM_EQUIP) || frameNm.equals(FRAME_NM_BILL)) {
                sikibetuTi = new int[4];
                sikibetuTi[0] = RenHaisnSbtConstants.ZEROHOU_CONTACT;
                sikibetuTi[1] = RenHaisnSbtConstants.INFO_CONTACT;
                sikibetuTi[2] = RenHaisnSbtConstants.INFO_PUBLISH;
                sikibetuTi[3] = RenHaisnSbtConstants.REN_END_CONTACT;
                renKubun = SupportRenrakuKbnCdConstants.CUSTOMER;
            // NTT-F/FE連絡先一覧の場合です。
            } else if (frameNm.equals(FRAME_NM_NTT)) {
                sikibetuTi = new int[3];
                sikibetuTi[0] = RenHaisnSbtConstants.KAKETUKE_RE;
                sikibetuTi[1] = RenHaisnSbtConstants.INFO_CONTACT;
                sikibetuTi[2] = RenHaisnSbtConstants.INFO_PUBLISH;
                renKubun = SupportRenrakuKbnCdConstants.NTTFFE_ORGANIZATION;
            }

            ArrayList resltList = new ArrayList();
            String[] renrakuId = new String[lst.size()];
            String hanyouKekka = null;
            String hanyouSousin = null;
            String hanyouJidou = null;

            for (int i = 0; lst.size() - 1 >= i; i++) {

                // NTTFFE用：連絡区分を組織に切り替えます
                if (frameNm.equals(FRAME_NM_NTT) && resultConst != 0 && resultConst == i) {
                    renKubun = SupportRenrakuKbnCdConstants.NTTFFE_ORGANIZATION;
                }

                HashMap record = null;
                HashMap rsetData = null;
                HashMap resltRecord = new HashMap();

                // Sophiaデータを取り出します。
                record = (HashMap)lst.get(i);
                String renHaisinId = null;

                // 連絡表示管理IDを取得します。
                SelectClause selClause = new SelectClause();
                WhereClause where = new WhereClause();
                OrderByClause ordClause = new OrderByClause();
                HintClause hintClauseSel = new HintClause();

                // ヒント句です。
                hintClauseSel.clear();
                hintClauseSel.setComment(HINT_SEL);

                // 簡易SELECT文を発行します。
                selClause.clear();
                where.clear();

                // SELECT文の項目です。
                selClause.setDistinct(true);
                selClause.column("A_REN_HAISN_ID");
                // 検索条件です。
                if (taiouID == null || taiouID.equals("")) {
                    where.longColumn("A_TAIOU_ID").isNull();
                } else {
                    where.longColumn("A_TAIOU_ID").equal(Long.parseLong(taiouID));
                }
                if (renKubun == SupportRenrakuKbnCdConstants.NTTFFE_ORGANIZATION) {
                    where.intColumn("A_RENRAKU_KBN").in(
                            new int[] {
                                SupportRenrakuKbnCdConstants.NTTFFE_ORGANIZATION,
                                SupportRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL
                            });
                } else {
                    where.intColumn("A_RENRAKU_KBN").equal(renKubun);
                }

                if (record.get("C_RENRAKU_KEY") == null || record.get("C_RENRAKU_KEY").equals("")) {
                    where.stringColumn("A_RENRAKU_ID").isNull();
                } else {
                    where.stringColumn("A_RENRAKU_ID").equal((String)record.get("C_RENRAKU_KEY"));
                }

                if (i != 0) {
                    // 重複チェックのため配列に格納します。
                    renrakuId[i] = (String)record.get("C_RENRAKU_KEY");
                }

                // SQL文を発行します。
                Iterator it1 =
                    SimpleSQLExecuter.select(conn, "E_REN_HAISN", selClause, where, hintClauseSel).iterator();

                // 重複した連絡先ＩＤの場合は連絡情報配信履歴データを取得しません。
                if (i != 0) {
                    for (int r = 0; renrakuId.length > r; r++) {
                        if (renrakuId[r] == null) {
                            renrakuId[r] = "";
                        }
                        if (renrakuId[r].equals(record.get("C_RENRAKU_KEY")) && i != r) {
                            it1 = null;
                            break;
                        }
                    }
                }

                if (it1 != null && it1.hasNext()) {

                    // 重複チェックのため配列に格納します。
                    renrakuId[i] = (String)record.get("C_RENRAKU_KEY");

                    rsetData = (HashMap)it1.next();
                    // 連絡先表示管理IDを取得します。
                    renHaisinId = String.valueOf(rsetData.get("A_REN_HAISN_ID"));

                    for (int len = 0; sikibetuTi.length - 1 >= len; len++) {
                        // 連絡・情報配信履歴テーブル情報を取得します。
                        selClause.clear();
                        where.clear();
                        ordClause.clear();
                        // ヒント句です。
                        hintClauseSel.clear();

                        // CWK2-0099 SI3 CWK2-0100 SI3修正開始
                        // hintClauseSel.setComment(HINT_SEL);
                        hintClauseSel.setComment(HINT_SEL_COUNT);
                        // CWK2-0099 SI3 CWK2-0100 SI3修正終了

                        where.longColumn("A_REN_HAISN_ID").equal(Long.parseLong(renHaisinId));
                        where.intColumn("A_REN_HAISN_SBT").equal(sikibetuTi[len]);

                        if (SimpleSQLExecuter.selectCount(conn, "E_REN_HAISN_S", where, hintClauseSel) != 0) {
                            selClause.clear();

                            // SELECT文の項目です。
                            selClause.setDistinct(true);
                            selClause.column("A_RENRAKU_DT");
                            selClause.column("A_RENRAKU_KEKA");
                            selClause.column("A_RENRAKU_AITE_NM");
                            selClause.column("A_RENRAKU_NAIYO");
                            selClause.column("A_SOSHIN_CD");
                            selClause.column("A_NG_YOUIN");
                            selClause.column("A_AUTO_KBN_CD");
                            selClause.column("A_REN_HAISN_SBT");

                            // order句作成
                            ordClause.column("A_RENRAKU_DT").desc();

                            // SQL文を発行します。
                            Iterator it2 =
                                SimpleSQLExecuter.select(
                                        conn, "E_REN_HAISN_S", selClause, where, ordClause, hintClauseSel).iterator();
                            // 連絡日時が一番新しいもののみ取得します。
                            if (it2.hasNext()) {
                                rsetData = (HashMap)it2.next();
                                // 画面表示情報を取得します。
                                date = (Date)(rsetData.get("A_RENRAKU_DT"));
                                resltRecord.put(
                                        CustContactListOfEquipResBO.RENRAKU_DT + len, String.valueOf(sdf.format(date)));
                                if (rsetData.get("A_RENRAKU_AITE_NM") == null) {
                                    resltRecord.put(
                                            CustContactListOfEquipResBO.RENRAKU_AITE_NM + len, null);
                                } else {
                                    resltRecord.put(
                                            CustContactListOfEquipResBO.RENRAKU_AITE_NM + len,
                                            String.valueOf(rsetData.get("A_RENRAKU_AITE_NM")));
                                }
                                resltRecord.put(
                                        CustContactListOfEquipResBO.RENRAKU_NAIYO + len,
                                        String.valueOf(rsetData.get("A_RENRAKU_NAIYO")));
                                resltRecord.put(
                                        CustContactListOfEquipResBO.REN_HAISN_SBT + len,
                                        String.valueOf(rsetData.get("A_REN_HAISN_SBT")));

                                // 汎用テーブル参照用key格納します。
                                hanyouKekka = String.valueOf(rsetData.get("A_RENRAKU_KEKA"));
                                hanyouSousin = String.valueOf(rsetData.get("A_SOSHIN_CD"));
                                hanyouJidou = String.valueOf(rsetData.get("A_AUTO_KBN_CD"));

                                // 結果がNGの場合はNG要因を設定します。
                                if (hanyouKekka.equals(String.valueOf(RenrakuKekaConstants.ERROR))) {
                                    resltRecord.put(
                                            CustContactListOfEquipResBO.NG_YOUIN + len,
                                            rsetData.get("A_NG_YOUIN"));
                                } else {
                                    resltRecord.put(
                                            CustContactListOfEquipResBO.NG_YOUIN + len,
                                            null);
                                }

                                // 汎用テーブルより連絡結果を取得します。
                                mapContactResult.get(hanyouKekka);
                                if (mapContactResult.containsKey(hanyouKekka)) {
                                    // CWK2-0013 PT3, CWK2-0029 PT3 追加開始
                                    // 連絡結果ＣＤを設定します。
                                    resltRecord.put("A_RENRAKU_KEKA_CD" + len, hanyouKekka);
                                    // CWK2-0013 PT3, CWK2-0029 PT3 追加終了
                                    // 連絡結果を取得します。
                                    resltRecord.put("A_RENRAKU_KEKA" + len, mapContactResult.get(hanyouKekka));
                                } else {
                                    // CWK2-0013 PT3, CWK2-0029 PT3 追加開始
                                    // 連絡結果ＣＤを設定します。
                                    resltRecord.put("A_RENRAKU_KEKA_CD" + len, null);
                                    // CWK2-0013 PT3, CWK2-0029 PT3 追加終了
                                    // 連絡結果を取得します。
                                    resltRecord.put("A_RENRAKU_KEKA" + len, null);
                                }

                                // 汎用テーブルより送信手段を取得します。
                                mapContactResult.get(hanyouKekka);
                                if (mapSendMeans.containsKey(hanyouSousin)) {
                                    // 送信手段を取得します。
                                    resltRecord.put("A_SOSHIN_CD" + len, mapSendMeans.get(hanyouSousin));
                                } else {
                                    // 送信手段を取得します。
                                    resltRecord.put("A_SOSHIN_CD" + len, null);
                                }

                                // 汎用テーブルより自動手動区分を取得します。
                                if (mapMovementDiv.containsKey(hanyouJidou)) {
                                    // 自動手動を取得します。
                                    resltRecord.put("A_AUTO_KBN_CD" + len, mapMovementDiv.get(hanyouJidou));
                                } else {
                                    // 自動手動を取得します。
                                    resltRecord.put("A_AUTO_KBN_CD" + len, null);
                                }
                            }
                            rsetData.clear();

                            it2 = null;
                        } else {
                            // ない場合NULLを格納する。
                            resltRecord.put("A_RENRAKU_DT" + len, null);
                            resltRecord.put("A_RENRAKU_KEKA" + len, null);
                            resltRecord.put("A_RENRAKU_AITE_NM" + len, null);
                            resltRecord.put("A_RENRAKU_NAIYO" + len, null);
                            resltRecord.put("A_SOSHIN_CD" + len, null);
                            resltRecord.put("A_NG_YOUIN" + len, null);
                            resltRecord.put("A_AUTO_KBN_CD" + len, null);
                            resltRecord.put("A_REN_HAISN_SBT" + len, null);
                        }

                        // NTTFFE連絡先一覧の場合
                        if (frameNm.equals(FRAME_NM_NTT)
                                && sikibetuTi[len] == RenHaisnSbtConstants.INFO_PUBLISH) {
                            // 受領確認日時を取得します。
                            selClause.clear();
                            where.clear();
                            ordClause.clear();
                            // ヒント句です。
                            hintClauseSel.clear();
                            hintClauseSel.setComment(HINT_SEL);

                            // SELECT文の項目です。
                            selClause.setDistinct(true);
                            selClause.column("A_AUDI_JRYO_DT");
                            where.longColumn("A_REN_HAISN_ID").equal(Long.parseLong(renHaisinId));

                            // SQL文を発行します。
                            Iterator it4 =
                                SimpleSQLExecuter.select(
                                        conn, "E_REN_HAISN_S", selClause, where, hintClauseSel).iterator();

                            if (it4.hasNext()) {
                                rsetData = (HashMap)it4.next();
                                if (rsetData.get("A_AUDI_JRYO_DT") != null) {
                                    // 受領確認日時を取得します。
                                    date = (Date)(rsetData.get("A_AUDI_JRYO_DT"));
                                    resltRecord.put("A_AUDI_JRYO_DT" + len, String.valueOf(sdf.format(date)));
                                } else {
                                    // ない場合NULLを格納する。
                                    resltRecord.put("A_AUDI_JRYO_DT" + len, null);
                                }
                            } else {
                                // ない場合NULLを格納する。
                                resltRecord.put("A_AUDI_JRYO_DT" + len, null);
                            }
                            it4 = null;
                        }

                    }
                }
                // Sophia側取得データを格納します。
                resltRecord.put("SOPHIA_DATA" + i, record);
                // 対応基本IDを登録します。
                resltRecord.put("A_TAIOU_ID", String.valueOf(taiouID));
                // nops側取得データを格納します。
                resltList.add(i, resltRecord);
                it1 = null;
            }

            if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof CustContactListOfEquipReqBO) {
                // 電文レスポンスに結果を格納します。
                resBoE.setResult(resltList);
                // ヘッダ情報を格納したBOを取り出します。
                SComContactHeaderGetResBO headInfoBO =
                    (SComContactHeaderGetResBO)componentContext.get(SComContactHeaderGetResBO.HEADER_INFO);
                // ヘッダ情報を取り出します。
                resBoE.setHeader(headInfoBO.getHeader());

                // reqBoを最終RESPONSE_MESSAGEとして登録します。
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBoE);

            } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof CustContactListOfBillReqBO) {
                // 電文レスポンスに結果を格納します。
                resBoB.setResult(resltList);
                // ヘッダ情報を格納したBOを取り出します。
                SComContactHeaderGetResBO headInfoBO =
                    (SComContactHeaderGetResBO)componentContext.get(SComContactHeaderGetResBO.HEADER_INFO);
                // ヘッダ情報を取り出します。
                resBoB.setHeader(headInfoBO.getHeader());

                // reqBoを最終RESPONSE_MESSAGEとして登録します。
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBoB);

            } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof NTTFFEContactListReqBO) {
                // 電文レスポンスに結果を格納します。
                resBoN.setResult(resltList);
                // ヘッダ情報を格納したBOを取り出します。
                SComContactHeaderGetResBO headInfoBO =
                    (SComContactHeaderGetResBO)componentContext.get(SComContactHeaderGetResBO.HEADER_INFO);
                // ヘッダ情報を取り出します。
                resBoN.setHeader(headInfoBO.getHeader());

                // reqBoを最終RESPONSE_MESSAGEとして登録します。
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBoN);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }
}

/*
 * $Log: SComContactListDispDataGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
