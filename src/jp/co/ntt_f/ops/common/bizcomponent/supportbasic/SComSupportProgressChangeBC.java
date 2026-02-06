package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.EKnsaConstants;
import jp.co.ntt_f.ops.common.constants.KaketukeCdConstants;
import jp.co.ntt_f.ops.common.constants.KaketukeReCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpcHyoujiFlgConstants;
import jp.co.ntt_f.ops.common.constants.RenDenCdConstants;
import jp.co.ntt_f.ops.common.constants.RenEndCdConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.common.constants.SyuuriCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
import jp.co.ntt_f.ops.common.constants.ZerohouCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応基本進捗情報更新クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/07/20 CWK2-0276PT2 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/17 内海 淳 初版
 * @author 2006/07/20 内海 淳 CWK2-0276PT2 対応
 */
public class SComSupportProgressChangeBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportProgressChangeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本進捗情報更新";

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
     * メッセージ出力です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComSupportProgressChangeBC.class);

    /**
     * ヒント句です。
     */
    private static final String SEL_HINT = DBUtil.createSelHintComment("SComSupportProgressChangeBC");

    /**
     * ヒント句です。
     */
    private static final String UPD_HINT = DBUtil.createUpdHintComment("SComSupportProgressChangeBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComSupportProgressChangeBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 対応基本進捗情報更新するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // BO定義
        SComSupportProgressChangeBO reqBo = null;

        if (MHH.isDebug()) {
            MHH.debug("### SComSupportProgressChangeBC Start ###");
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

            // 電文からリクエストBOを取得
            reqBo = (SComSupportProgressChangeBO)componentContext.get(SComSupportProgressChangeBO.REQUEST_MESSAGE_KEY);

            if (reqBo.getTaiouId() == NullValueConstants.LONG_NULL) {
                if (MHH.isDebug()) {
                    MHH.debug("### 対応基本ＩＤ = null ###");
                }
                return;
            }

            // 対応情報取得処理
            if (!getTaiouInfo(conn, reqBo)) {
                if (MHH.isDebug()) {
                    MHH.debug("### 対応基本情報が存在しない ###");
                }
                return;
            }

            // 対応基本IDに紐付く 対応履歴情報の取得処理
            Iterator it = getTaiourInfo(conn, reqBo);

            // ステータス設定処理
            setTaiouProgress(reqBo, it);

            // 対応基本情報更新処理
            updTaiouInfo(conn, reqBo);

        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("### SQLException ###");
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (MHH.isDebug()) {
                MHH.debug("### SComSupportProgressChangeBC End ###");
            }
        }
    }

    /**
     * <p>[概 要] 対応情報取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo リクエストＢＯ
     * @return 取得結果
     * @throws SQLException データベースアクセスエラー
     */
    private boolean getTaiouInfo(DBConnection conn, SComSupportProgressChangeBO reqBo)
            throws SQLException {

        HintClause hintClause = new HintClause();
        hintClause.setComment(SEL_HINT);
        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HashMap data = null; //取得データ

        // SELECT文の項目です。
        select.column("A_ZEROHOU_SU");
        select.column("A_EKNSA_CD");
        select.column("A_TAIOU_JYOUTAI");

        // 検索条件です。
        where.longColumn("A_TAIOU_ID").equal(reqBo.getTaiouId());

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_TAIOU", select, where, hintClause).iterator();
        if (it.hasNext()) {
            data = (HashMap)it.next();

            if (data.get("A_ZEROHOU_SU") != null) {
                reqBo.setZerohouSu(Integer.parseInt(String.valueOf(data.get("A_ZEROHOU_SU"))));
            }
            if (data.get("A_EKNSA_CD") != null) {
                reqBo.setEknsaCd(Integer.parseInt(String.valueOf(data.get("A_EKNSA_CD"))));
            }
            if (data.get("A_TAIOU_JYOUTAI") != null) {
                reqBo.setTaiouJyoutai(Integer.parseInt(String.valueOf(data.get("A_TAIOU_JYOUTAI"))));
            }
            return true;
        } else {
            return false;
        }
    }

    /**
     * <p>[概 要] 対応基本IDに紐付く 対応履歴情報の取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo リクエストＢＯ
     * @return 対応履歴情報
     * @throws SQLException データベースアクセスエラー
     */
    private Iterator getTaiourInfo(DBConnection conn, SComSupportProgressChangeBO reqBo)
            throws SQLException {

        HintClause hintClause = new HintClause();
        hintClause.setComment(SEL_HINT);
        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();

        // SELECT文の項目です。
        select.column("A_TAIOU_KBN");
        select.column("A_RENRAKU_KEKA");

        // 検索条件です。
        where.longColumn("A_TAIOU_ID").equal(reqBo.getTaiouId());

        // 処理実行
        return SimpleSQLExecuter.select(conn, "E_TAIOUR", select, where, hintClause).iterator();
    }

    /**
     * <p>[概 要] 対応基本IDに紐付く 対応履歴情報の取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBo リクエストＢＯ
     * @param it 対応履歴情報
     */
    private void setTaiouProgress(SComSupportProgressChangeBO reqBo, Iterator it) {

        HashMap itReslt = null;
        int iTaiouJyoutai = TaiouJyoutaiCdConstants.YET;    // 対応前
        int iTaiouKbn = NullValueConstants.INT_NULL;
        int iRenrakuKeka = NullValueConstants.INT_NULL;

        int zerohouE = 0;
        int renEndE = 0;

        // 初期値設定
        int nowEknsa = reqBo.getEknsaCd();
        reqBo.setRenDenCd(RenDenCdConstants.YET);           // 未実施
        reqBo.setKaketukeReCd(KaketukeReCdConstants.YET);   // 未実施
        reqBo.setKaketukeCd(KaketukeCdConstants.YET);       // 未実施
        reqBo.setSyuuriCd(SyuuriCdConstants.YET);           // 未実施
        reqBo.setEknsaCd(EKnsaConstants.YET);               // 未実施

        while (it.hasNext()) {
            itReslt = (HashMap)it.next();
            if (itReslt.get("A_TAIOU_KBN") == null) {
                continue;
            } else {
                iTaiouKbn = Integer.parseInt(itReslt.get("A_TAIOU_KBN").toString());
            }
            if (itReslt.get("A_RENRAKU_KEKA") == null) {
                iRenrakuKeka = NullValueConstants.INT_NULL;
            } else {
                iRenrakuKeka = Integer.parseInt(itReslt.get("A_RENRAKU_KEKA").toString());
            }

            if (iTaiouKbn == TaiouKbnConstants.ZEROHOU_CONTACT || iTaiouKbn == TaiouKbnConstants.REN_END_CONTACT
                    || iTaiouKbn == TaiouKbnConstants.CUSTOMER_SRCH || iTaiouKbn == TaiouKbnConstants.INFO_CONTACT
                    || iTaiouKbn == TaiouKbnConstants.INFO_PUBLISH || iTaiouKbn == TaiouKbnConstants.KAKETUKE_RE
                    || iTaiouKbn == TaiouKbnConstants.REN_DEN || iTaiouKbn == TaiouKbnConstants.MAKERREN
                    || iTaiouKbn == TaiouKbnConstants.KAKETUKE || iTaiouKbn == TaiouKbnConstants.ENTER
                    || iTaiouKbn == TaiouKbnConstants.EXIT || iTaiouKbn == TaiouKbnConstants.SYUURI
                    || iTaiouKbn == TaiouKbnConstants.TEMP_RECOVERY || iTaiouKbn == TaiouKbnConstants.RECOVERY
                    || iTaiouKbn == TaiouKbnConstants.DECLARATION || iTaiouKbn == TaiouKbnConstants.WORK_DISCOVERY
                    || iTaiouKbn == TaiouKbnConstants.EKNSA || iTaiouKbn == TaiouKbnConstants.REQ) {
                //対応中（対応が開始された時）を表します。
                iTaiouJyoutai = TaiouJyoutaiCdConstants.EXECUTING;
            }

            // ０報連絡
            if (iTaiouKbn == TaiouKbnConstants.ZEROHOU_CONTACT
                    && iRenrakuKeka == RenrakuKekaConstants.SUCCESS) {
                zerohouE++;
            // 電力会社連絡
            } else if (iTaiouKbn == TaiouKbnConstants.REN_DEN
                    && iRenrakuKeka == RenrakuKekaConstants.SUCCESS) {
                reqBo.setRenDenCd(RenDenCdConstants.FIN);           // 連絡完了
            // 駆付け要請
            } else if (iTaiouKbn == TaiouKbnConstants.KAKETUKE_RE
                    && iRenrakuKeka == RenrakuKekaConstants.SUCCESS) {
                reqBo.setKaketukeReCd(KaketukeReCdConstants.FIN);   // 連絡完了
            // 駆付け
            } else if (iTaiouKbn == TaiouKbnConstants.KAKETUKE
                    && reqBo.getKaketukeCd() == KaketukeCdConstants.YET) {
                reqBo.setKaketukeCd(KaketukeCdConstants.EXECUTING); // 駆付け中
            // 入局
            } else if (iTaiouKbn == TaiouKbnConstants.ENTER
                    && (reqBo.getKaketukeCd() == KaketukeCdConstants.YET
                        || reqBo.getKaketukeCd() == KaketukeCdConstants.EXECUTING)) {
                reqBo.setKaketukeCd(KaketukeCdConstants.FIN);       // 駆付け完了
            // 修理・措置
            } else if (iTaiouKbn == TaiouKbnConstants.SYUURI
                    && reqBo.getSyuuriCd() == SyuuriCdConstants.YET) {
                reqBo.setSyuuriCd(SyuuriCdConstants.EXECUTING);     // 修理・措置中
            // 仮回復
            } else if (iTaiouKbn == TaiouKbnConstants.TEMP_RECOVERY
                    && (reqBo.getSyuuriCd() == SyuuriCdConstants.YET
                        || reqBo.getSyuuriCd() == SyuuriCdConstants.EXECUTING)) {
                reqBo.setSyuuriCd(SyuuriCdConstants.SUB_RECOVERY);  // 仮回復
            // 本回復
            } else if (iTaiouKbn == TaiouKbnConstants.RECOVERY
                    && (reqBo.getSyuuriCd() == SyuuriCdConstants.YET
                        || reqBo.getSyuuriCd() == SyuuriCdConstants.EXECUTING
                        || reqBo.getSyuuriCd() == SyuuriCdConstants.SUB_RECOVERY)) {
                reqBo.setSyuuriCd(SyuuriCdConstants.RECOVERY);      // 本回復
            // 最終検査
            } else if (iTaiouKbn == TaiouKbnConstants.EKNSA) {
                reqBo.setEknsaCd(EKnsaConstants.FIN);
                // 未実施から検査完了に更新した場合のみ、ＯＰＣ表示区分を非表示にする。
                if (nowEknsa == EKnsaConstants.YET) {
                    reqBo.setOpcHyoujiFlg(OpcHyoujiFlgConstants.HIHYOUJI);
                }
            // 終報連絡
            } else if (iTaiouKbn == TaiouKbnConstants.REN_END_CONTACT
                    && iRenrakuKeka == RenrakuKekaConstants.SUCCESS) {
                renEndE++;
            }
        }

        // 進捗よりステータスの確定を行う。
        //CWK2-0276PT2 追加開始
        if (reqBo.getZerohouSu() != 0
                && reqBo.getZerohouSu() != NullValueConstants.INT_NULL) {
        //CWK2-0276PT2 追加終了
            // ０報連絡状態ＣＤ
            if (zerohouE == 0) {
                reqBo.setZerohouCd(ZerohouCdConstants.YET);         // 未実施
            } else if (zerohouE >= reqBo.getZerohouSu()) {
                reqBo.setZerohouCd(ZerohouCdConstants.FIN);         // 連絡完了
            } else {
                reqBo.setZerohouCd(ZerohouCdConstants.EXECUTING);   // 連絡中
            }
            // ０報連絡終了数
            reqBo.setZerohouE(zerohouE);
        //CWK2-0276PT2 追加開始
        } else {
            // ０報・終報連絡必要数が未設定の場合
            // ０報連絡状態ＣＤ
            reqBo.setZerohouCd(ZerohouCdConstants.YET);             // 未実施
            // ０報連絡終了数
            reqBo.setZerohouE(0);
        }

        if (reqBo.getZerohouSu() != 0
                && reqBo.getZerohouSu() != NullValueConstants.INT_NULL) {
        //CWK2-0276PT2 追加終了
            // 終報連絡状態ＣＤ
            if (renEndE == 0) {
                reqBo.setRenEndCd(RenEndCdConstants.YET);           // 未実施
            } else if (renEndE >= reqBo.getZerohouSu()) {
                reqBo.setRenEndCd(RenEndCdConstants.FIN);           // 連絡完了
            } else {
                reqBo.setRenEndCd(RenEndCdConstants.EXECUTING);     // 連絡中
            }
            // 終報連絡終了数
            reqBo.setRenEndE(renEndE);
        //CWK2-0276PT2 追加開始
        } else {
            // ０報・終報連絡必要数が未設定の場合
            // 終報連絡状態ＣＤ
            reqBo.setRenEndCd(RenEndCdConstants.YET);               // 未実施
            // 終報連絡終了数
            reqBo.setRenEndE(0);
        }
        //CWK2-0276PT2 追加終了
        // 対応状態ＣＤ
        if (iTaiouJyoutai == TaiouJyoutaiCdConstants.EXECUTING) {
            // 対応状態ＣＤ、対応中フラグは 未対応→対応中の場合のみ更新
            if (reqBo.getTaiouJyoutai() == TaiouJyoutaiCdConstants.FIN) {
                reqBo.setTaiocyuFlg(iTaiouJyoutai);
            } else {
                reqBo.setTaiouJyoutai(iTaiouJyoutai);
                reqBo.setTaiocyuFlg(iTaiouJyoutai);
            }
        }
    }

    /**
     * <p>[概 要] 対応基本情報更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo リクエストＢＯ
     * @throws SQLException データベースアクセスエラー
     */
    private void updTaiouInfo(DBConnection conn, SComSupportProgressChangeBO reqBo)
            throws SQLException {

        HintClause hintClause = new HintClause();
        hintClause.setComment(UPD_HINT);
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();

        // UPDATE文の項目です。
        if (reqBo.getTaiouJyoutai() != NullValueConstants.INT_NULL) {
            update.intColumn("A_TAIOU_JYOUTAI").setValue(reqBo.getTaiouJyoutai());
        }
        if (reqBo.getTaiocyuFlg() != NullValueConstants.INT_NULL) {
            update.intColumn("A_TAIOCYU_FLG").setValue(reqBo.getTaiocyuFlg());
        }
        update.intColumn("A_ZEROHOU_CD").setValue(reqBo.getZerohouCd());
        update.intColumn("A_ZEROHOU_E").setValue(reqBo.getZerohouE());
        update.intColumn("A_REN_DEN_CD").setValue(reqBo.getRenDenCd());
        update.intColumn("A_KAKETUKE_RE_CD").setValue(reqBo.getKaketukeReCd());
        update.intColumn("A_KAKETUKE_CD").setValue(reqBo.getKaketukeCd());
        update.intColumn("A_SYUURI_CD").setValue(reqBo.getSyuuriCd());
        update.intColumn("A_EKNSA_CD").setValue(reqBo.getEknsaCd());
        update.intColumn("A_REN_END_CD").setValue(reqBo.getRenEndCd());
        update.intColumn("A_REN_END_E").setValue(reqBo.getRenEndE());
        if (reqBo.getOpcHyoujiFlg() != NullValueConstants.INT_NULL) {
            update.intColumn("A_OPC_HYOUJI_FLG").setValue(reqBo.getOpcHyoujiFlg());
        }
        update.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();

        // 検索条件です。
        where.longColumn("A_TAIOU_ID").equal(reqBo.getTaiouId());

        // 処理実行
        SimpleSQLExecuter.update(conn, "E_TAIOU", update, where, hintClause, true);
    }
}

/*
 * $Log: SComSupportProgressChangeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
