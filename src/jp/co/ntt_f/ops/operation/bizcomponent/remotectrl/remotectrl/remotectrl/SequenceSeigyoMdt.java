package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
// CWK2-0083SP 削除開始
// import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// CWK2-0083SP 削除終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 制御依頼日時シーケンス取得用クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/19 CWK2-0083 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/5/19 野崎 啓史 CWK2-0083 SP 機能改善
 */
public final class SequenceSeigyoMdt {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SequenceSeigyoMdt.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SequenceSeigyoMdt.class);

    /**
     * 制御依頼日時用カウンタの最大値です。
     */
    private static final int SEIGYOMDTCOUNTER_MAX = 999;

    /**
     * デフォルトのMACS温度取得処理(サーバ側)タイマ間隔です。
     */
    private static final int DEFAULT_ONDO_GET_INTERVAL = 10;

    /**
     * 汎用コードマスタコード値"0"です。
     */
    private static final String CODEPROP_ZERO = "0";

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("SequenceSeigyoMdt");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SequenceSeigyoMdt() {
    }

    /**
     * <p>[概 要] 制御依頼日時取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param seigyoGid 制御グループID
     * @param contlKbn 制御区分
     * @param seigyoMdt 温度取得次要求時間
     * @return 制御依頼日時(yyMMddHHmmss9999)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    // CWK2-0083SP 修正開始
    // public static synchronized String getSeigyoMdt(DBConnection conn, long seigyoGid, int contlKbn)
    public static synchronized String getSeigyoMdt(DBConnection conn, long seigyoGid, int contlKbn, String seigyoMdt)
    // CWK2-0083SP 修正終了
                                   throws BusinessComponentException {

        // CWK2-0083SP 追加開始
        // 温度取得次要求時間が未取得の場合は現在日時を設定
        if (seigyoMdt == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss");
            seigyoMdt = simpleDateFormat.format(new java.util.Date());
        } else {
            seigyoMdt = seigyoMdt.substring(0, 12);
        }
        // CWK2-0083SP 追加終了

        ArrayList list = null;

        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause orderClause = new OrderByClause();

        // ヒント句の設定
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_SEIGYO_MDT");
        // 検索条件
        where.longColumn("A_SEIGYO_GID").equal(seigyoGid);
        where.intColumn("A_CONTL_KBN").equal(contlKbn);
        // CWK2-0083SP 追加開始
        where.stringColumn("A_SEIGYO_MDT").between(seigyoMdt + "0000", seigyoMdt + "9999");
        // CWK2-0083SP 追加終了
        // ソート条件
        orderClause.column("A_SEIGYO_MDT").desc();

        try {
            // 処理実行
            list = (ArrayList)SimpleSQLExecuter.select(conn, "E_SEIGYO_REQ", selClause, where,
                    orderClause, hintClauseSel);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        int mdtCnt = 0;
        if (list.size() > 0) {
            HashMap mdtData = (HashMap) list.get(0);    // 1レコード目を取得
            String mdt = ((String)mdtData.get("A_SEIGYO_MDT")).trim();
            // CWK2-0083SP 修正開始
            // mdtCnt = Integer.parseInt(mdt.substring(mdt.length() - 4, mdt.length() - 1)) + 1;
            mdtCnt = Integer.parseInt(mdt.substring(mdt.length() - 3, mdt.length())) + 1;
            // CWK2-0083SP 修正終了
            if (mdtCnt > SEIGYOMDTCOUNTER_MAX) {
                mdtCnt = 1;
            }
        } else {
            mdtCnt = 1;
        }

        // CWK2-0083SP 削除開始
        // SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss");
        // String seigyoMdt = null;

        // // 制御区分が"4"(MACS温度取得)の場合のみ、現在の時刻にタイマ間隔を加えた年月日時分を取得する
        // if (contlKbn == ContlKbnCdConstants.TEMPT_GET) {
        //     try {
        //         // MACS温度取得処理(サーバ側)タイマ間隔の取得と遠隔制御Enへのレコード検索間隔の取得
        //         int ondoGetInterval = MultipurpCodeManager.getTimerProperty(conn,
        //                 MultipurpCodeManager.MACS_ONDO_GET_INTERVAL,
        //                 CODEPROP_ZERO,
        //                 MultipurpCodeManager.CODE_PROP1,
        //                 DEFAULT_ONDO_GET_INTERVAL);

        //         // 現在時刻にタイマ日時を加えた年月日時分を取得
        //         seigyoMdt = simpleDateFormat.format(
        //                 new java.util.Date(System.currentTimeMillis() + ondoGetInterval * 1000));

        //             } catch (SQLException e) {
        //         // データベース異常
        //         throw new BusinessComponentException(e.getMessage(), e);
        //  }

        //         } else {

        //  // 制御区分が"4"以外の場合は、現在の年月日時分を取得する
        //  seigyoMdt = simpleDateFormat.format(new java.util.Date());
        // }
        // CWK2-0083SP 削除終了

        // 取得した年月日時分にカウントと制御区分を連結した文字列を返す
        DecimalFormat decimalFormat = new DecimalFormat("000");
        String cnt = decimalFormat.format(mdtCnt);
        // CWK2-0083SP 修正開始
        // return  seigyoMdt + cnt + String.valueOf(contlKbn);
        switch (contlKbn) {
        case ContlKbnCdConstants.TEMPT_CHANGE:
            contlKbn = 4;
            break;
        case ContlKbnCdConstants.TEMPT_GET:
            contlKbn = 5;
        default:
            break;
        }
        return  seigyoMdt + String.valueOf(contlKbn) + cnt;
        // CWK2-0083SP 修正終了
    }
}

/*
 * $Log: SequenceSeigyoMdt.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
