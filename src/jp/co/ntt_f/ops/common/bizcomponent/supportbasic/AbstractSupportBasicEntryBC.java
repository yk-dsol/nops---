package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
//CWK2-0054FC 削除
//import jp.co.ntt_f.ops.common.constants.EKnsaConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
//CWK2-0054FC 削除開始
//import jp.co.ntt_f.ops.common.constants.KaketukeCdConstants;
//import jp.co.ntt_f.ops.common.constants.KaketukeReCdConstants;
////CWK2-0139SP 追加
//import jp.co.ntt_f.ops.common.constants.OpcHyoujiFlgConstants;
//import jp.co.ntt_f.ops.common.constants.RenDenCdConstants;
//import jp.co.ntt_f.ops.common.constants.RenEndCdConstants;
//import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
//import jp.co.ntt_f.ops.common.constants.SyuuriCdConstants;
//import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
//import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
//import jp.co.ntt_f.ops.common.constants.ZerohouCdConstants;
//CWK2-0054FC 削除終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import java.util.Calendar;
import java.sql.Timestamp;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;

/**
 * <p>[概 要] 対応基本の共通クラスにおいて共通の処理を行うユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] このクラスは対応基本登録共通クラス、対応履歴登録共通クラスで共通のコードをまとめるために作成したクラスです。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/11/15 CWK2-0050PT 対応。
 *            2006/02/03 CWK2-0197PT 対応。
 *            2006/04/28 CWK2-0139SP 対応。
 *            2006/05/18 CWK2-0054FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史 初版
 * @author 2006/04/28 内海 淳 CWK2-0139SP 対応
 * @author 2006/05/18 内海 淳 CWK2-0054FC 対応
 */
public abstract class AbstractSupportBasicEntryBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSupportBasicEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public AbstractSupportBasicEntryBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 対応基本TBL、対応履歴TBLの更新と登録の前に行う共通の処理を行います。</p>
     * <p>[詳 細] 「対応情報登録に使用する項目(主に和名）を取得」、「対応装置種別CDの取得」<br>
     * 等の制御をします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo リクエストBO
     * @throws SQLException SQL例外
     * @throws EscapeBusinessComponentException  コンポーネント実行例外
     * @throws BusinessComponentException  コンポーネント実行例外
     */
    public void preprocessing(DBConnection conn, SComSupportBasicEntryBO reqBo)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 発生日時、復旧日時を設定します。
        setDts(reqBo);
    }

    /**
     * <p>[概 要] 対応基本TBL、対応履歴TBLの更新と登録の前に行う共通の処理を行います。</p>
     * <p>[詳 細] 「対応情報登録に使用する項目(主に和名）を取得」、「対応装置種別CDの取得」<br>
     * 等の制御をします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo リクエストBO
     * @throws SQLException SQL例外
     * @throws EscapeBusinessComponentException  コンポーネント実行例外
     * @throws BusinessComponentException  コンポーネント実行例外
     */
    public void preprocessing2(DBConnection conn, SComSupportBasicEntryBO reqBo)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 発生日時、復旧日時を設定します。
        setDts(reqBo);
    }

    /**
     * <p>[概 要] 発生日時、復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストＢＯ
     */
    private void setDts(SComSupportBasicEntryBO req) {

        // 現在日付の取得
        Calendar calendar = Calendar.getInstance();
        Timestamp now = new Timestamp(calendar.getTimeInMillis());

        if (HeHuFlgConstants.GENERATING == req.getHeHuFlg()) {
            // パラメータ．発生・復旧フラグが発生の時、
            // かつ、発生日時が未設定の場合 発生日時に現在日付を設定する。
            if (req.getHatuDt() == null) {
                req.setHatuDt(now);
            }
        } else if (HeHuFlgConstants.RESTORATION == req.getHeHuFlg()) {
            // パラメータ．発生・復旧フラグが復旧の時、
            // かつ、復旧日時が未設定の場合 復旧日時に現在日付を設定する。
            if (req.getHukuDt() == null) {
                req.setHukuDt(now);
            }
        }
    }

    //CWK2-0054FC 削除開始
    ///**
    // * <p>[概 要] 対応基本情報より現在の進捗の設定を行う。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param kihonBo 対応基本情報
    // * @param taiouKbn 対応区分
    // */
    //public void setSintyoku(SComSupportBasicEntryBO kihonBo, int taiouKbn) {
    //
    //    // 進捗情報取得
    //    int iTaiouJyoutai = kihonBo.getTaiouJyoutai();
    //    int iZerohouCd = kihonBo.getZerohouCd();
    //    int iZerohouSu = kihonBo.getZerohouSu();
    //    int iZerohouE = kihonBo.getZerohouE();
    //    int iRenDenCd = kihonBo.getRenDenCd();
    //    int iKaketukeReCd = kihonBo.getKaketukeReCd();
    //    int iKaketukeCd = kihonBo.getKaketukeCd();
    //    int iSyuuriCd = kihonBo.getSyuuriCd();
    //    int iEknsaCd = kihonBo.getEknsaCd();
    //    int iRenEndCd = kihonBo.getRenEndCd();
    //    int iRenEndE = kihonBo.getRenEndE();
    //    //CWK2-0139SP 追加
    //    boolean opcChangeFlg = false;
    //
    //    if (taiouKbn == TaiouKbnConstants.ZEROHOU_CONTACT || taiouKbn == TaiouKbnConstants.REN_END_CONTACT
    //            || taiouKbn == TaiouKbnConstants.CUSTOMER_SRCH || taiouKbn == TaiouKbnConstants.INFO_CONTACT
    //            || taiouKbn == TaiouKbnConstants.INFO_PUBLISH || taiouKbn == TaiouKbnConstants.KAKETUKE_RE
    //            || taiouKbn == TaiouKbnConstants.REN_DEN || taiouKbn == TaiouKbnConstants.MAKERREN
    //            || taiouKbn == TaiouKbnConstants.KAKETUKE || taiouKbn == TaiouKbnConstants.ENTER
    //            || taiouKbn == TaiouKbnConstants.EXIT || taiouKbn == TaiouKbnConstants.SYUURI
    //            || taiouKbn == TaiouKbnConstants.TEMP_RECOVERY || taiouKbn == TaiouKbnConstants.RECOVERY
    //            || taiouKbn == TaiouKbnConstants.DECLARATION || taiouKbn == TaiouKbnConstants.WORK_DISCOVERY
    //            || taiouKbn == TaiouKbnConstants.EKNSA || taiouKbn == TaiouKbnConstants.REQ) {
    //        if (iTaiouJyoutai == TaiouJyoutaiCdConstants.YET) {
    //            //対応中（対応が開始された時）を表します。
    //            iTaiouJyoutai = TaiouJyoutaiCdConstants.EXECUTING;
    //        }
    //    }
    //
    //    if (taiouKbn == TaiouKbnConstants.ZEROHOU_CONTACT
    //            && kihonBo.getRenrakuKeka() == RenrakuKekaConstants.SUCCESS) {
    //        // 0報連絡
    //        iZerohouE++;    // 0報連絡終了数カウントアップ
    //        if (iZerohouSu > 0) {
    //            if (iZerohouE < iZerohouSu) {
    //                // 0報連絡終了数が0報・終報連絡必要数未満の場合
    //                if (iZerohouCd == ZerohouCdConstants.YET) {
    //                    iZerohouCd = ZerohouCdConstants.EXECUTING;      // 連絡中設定
    //                }
    //            } else {
    //                // 0報連絡終了数が0報・終報連絡必要数以上の場合
    //                iZerohouCd = ZerohouCdConstants.FIN;
    //            }
    //        }
    //    } else if (taiouKbn == TaiouKbnConstants.REN_DEN
    //            && kihonBo.getRenrakuKeka() == RenrakuKekaConstants.SUCCESS) {
    //        // 電力会社連絡
    //        if (iRenDenCd == RenDenCdConstants.YET) {
    //            iRenDenCd = RenDenCdConstants.FIN;
    //        }
    //    } else if (taiouKbn == TaiouKbnConstants.KAKETUKE_RE
    //            && kihonBo.getRenrakuKeka() == RenrakuKekaConstants.SUCCESS) {
    //        // 駆付け要請
    //        if (iKaketukeReCd == KaketukeReCdConstants.YET) {
    //            iKaketukeReCd = KaketukeReCdConstants.FIN;
    //        }
    //    } else if (taiouKbn == TaiouKbnConstants.KAKETUKE) {
    //        // 駆付け
    //        if (iKaketukeCd == KaketukeCdConstants.YET) {
    //            iKaketukeCd = KaketukeCdConstants.EXECUTING;
    //        }
    //    } else if (taiouKbn == TaiouKbnConstants.ENTER) {
    //        // 入局
    //        if (iKaketukeCd == KaketukeCdConstants.YET
    //                || iKaketukeCd == KaketukeCdConstants.EXECUTING) {
    //            iKaketukeCd = KaketukeCdConstants.FIN;
    //        }
    //    } else if (taiouKbn == TaiouKbnConstants.SYUURI) {
    //        // 修理・措置
    //        if (iSyuuriCd == SyuuriCdConstants.YET) {
    //            iSyuuriCd = SyuuriCdConstants.EXECUTING;
    //        }
    //    } else if (taiouKbn == TaiouKbnConstants.TEMP_RECOVERY) {
    //        // 仮回復
    //        if (iSyuuriCd == SyuuriCdConstants.YET
    //                || iSyuuriCd == SyuuriCdConstants.EXECUTING) {
    //            iSyuuriCd = SyuuriCdConstants.SUB_RECOVERY;
    //        }
    //    } else if (taiouKbn == TaiouKbnConstants.RECOVERY) {
    //        // 本回復
    //        if (iSyuuriCd == SyuuriCdConstants.YET
    //                || iSyuuriCd == SyuuriCdConstants.EXECUTING
    //                || iSyuuriCd == SyuuriCdConstants.SUB_RECOVERY) {
    //            iSyuuriCd = SyuuriCdConstants.RECOVERY;
    //        }
    //    } else if (taiouKbn == TaiouKbnConstants.REN_END_CONTACT
    //            && kihonBo.getRenrakuKeka() == RenrakuKekaConstants.SUCCESS) {
    //        // 終報連絡
    //        iRenEndE++;    // 終報連絡終了数カウントアップ
    //        if (iZerohouSu > 0) {
    //            if (iRenEndE < iZerohouSu) {
    //                // 終報連絡終了数が0報・終報連絡必要数未満の場合
    //                if (iRenEndCd == RenEndCdConstants.YET) {
    //                    iRenEndCd = RenEndCdConstants.EXECUTING;    // 連絡中設定
    //                }
    //            } else {
    //                // 終報連絡終了数が0報・終報連絡必要数以上の場合
    //                iRenEndCd = RenEndCdConstants.FIN;
    //            }
    //        }
    //    } else if (taiouKbn == TaiouKbnConstants.EKNSA) {
    //        // 最終検査
    //        if (iEknsaCd == EKnsaConstants.YET) {
    //            iEknsaCd = EKnsaConstants.FIN;
    //            //CWK2-0139SP 追加
    //            opcChangeFlg = true;
    //        }
    //    }
    //
    //    // 進捗情報設定
    //    kihonBo.setTaiouJyoutai(iTaiouJyoutai);
    //    kihonBo.setZerohouCd(iZerohouCd);
    //    kihonBo.setZerohouSu(iZerohouSu);
    //    kihonBo.setZerohouE(iZerohouE);
    //    kihonBo.setRenDenCd(iRenDenCd);
    //    kihonBo.setKaketukeReCd(iKaketukeReCd);
    //    kihonBo.setKaketukeCd(iKaketukeCd);
    //    kihonBo.setSyuuriCd(iSyuuriCd);
    //    kihonBo.setEknsaCd(iEknsaCd);
    //    kihonBo.setRenEndCd(iRenEndCd);
    //    kihonBo.setRenEndE(iRenEndE);
    //    //CWK2-0139SP 追加開始
    //    if (opcChangeFlg) {
    //        // 最終検査状態ＣＤの更新時のみ、ＯＰＣ区分を非表示に設定する。
    //        kihonBo.setOpcHyoujiFlg(OpcHyoujiFlgConstants.HIHYOUJI);
    //    }
    //    //CWK2-0139SP 追加終了
    //}
    //CWK2-0054FC 削除終了
}

/*
 * $Log: AbstractSupportBasicEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
