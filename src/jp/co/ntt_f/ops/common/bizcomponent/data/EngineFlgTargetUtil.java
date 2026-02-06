package jp.co.ntt_f.ops.common.bizcomponent.data;

import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
//CWK2-0035PT2 追加行
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;

/**
 * <p>[概 要] エンジン有無フラグ更新対象のビルを検索用ユーティリティクラスです。</p>
 * <p>        エンジンフラグ更新前の一時的なレコード更新(ESにあり)、</p>
 * <p>        レコード追加(ESになし)対象のSQL文を含みます。</p>
 * <p>[詳 細] エンジンフラグの更新処理は複数のSQL文(DAO)で更新しています。</p>
 * <p>        ここではエンジンフラグ更新全般について記述しています。</p>
 * <p>        このDAOのみの処理ではないことに留意してください。</p>
 * <p>        エンジン有無フラグ(以下エンジンフラグと記す)は次のとおりです。</p>
 * <p>        2:設備運転状態.設備識別CD = E00 かつ 親ビル</p>
 * <p>        1:設備運転状態.設備識別CD = E00</p>
 * <p>        3:子ビル</p>
 * <p>        0:上記以外</p>
 * <p>        優先順位は 2 > 1 > 3 > 0 です。</p>
 * <p>        上記をまとめて全パターンを一覧にすると以下のとおりです。</p>
 * <p>        №1 エンジンフラグ = 2 設備運転状態( = E00) ビル階層(親ビル)</p>
 * <p>        №2 エンジンフラグ = 2 設備運転状態( = E00) ビル階層(子ビル)</p>
 * <p>        №3 エンジンフラグ = 0 設備運転状態(!= E00) ビル階層(親ビル)</p>
 * <p>        №4 エンジンフラグ = 3 設備運転状態(!= E00) ビル階層(子ビル)</p>
 * <p>        №5 エンジンフラグ = 1 設備運転状態( = E00) ビル階層(なし)</p>
 * <p>        №6 エンジンフラグ = 0 設備運転状態(!= E00) ビル階層(なし)</p>
 * <p>        №7 エンジンフラグ = 0 設備運転状態(なし)   ビル階層(親ビル)</p>
 * <p>        №8 エンジンフラグ = 3 設備運転状態(なし)   ビル階層(子ビル)</p>
 * <p>        №9 エンジンフラグ = 0 設備運転状態(なし)   ビル階層(なし)</p>
 * <p>        ※(!= E00)はE00が1レコードもないことを示す。</p>
 * <p></p>
 * <p>        まず当DAOの条件に合致するビルの更新を行いますが、</p>
 * <p>        「ビルEnは1回の肩たたきにより、1レコードの履歴化」という仕様があります。</p>
 * <p>        ESテーブルを参照し、ESテーブルに該当するビルがあれば、</p>
 * <p>        そのレコードは履歴化されているはずです。それ以外はまだ履歴化されていません。</p>
 * <p>        このレコードのあるなしを統一する為に、まず始めに履歴化を行い、</p>
 * <p>        その上でまとめてエンジンフラグの更新を行います。</p>
 * <p>        エンジンフラグの更新対象を明確にする為、UPDATE及びINSERTのエンジンフラグは一時的な -9 にしています。</p>
 * <p>        実際のエンジンフラグに更新する際には 一時的な -9 を条件に追加し、2重UPDATEが実行されないようにしてます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/06/19 広瀬 直之 CWK2-0035PT2
 */
public final class EngineFlgTargetUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngineFlgTargetUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ダミーのエンジンフラグです。
     */
    public static final int DUMMY_ENGINE_FLG = -9;

    /**
     * No.1の抽出条件SQL文です。
     */
    public static final String SQL_1 =
        "SELECT "
        +           "BL.A_BILL_ID "
        +       "FROM "
        +           "E_UNTEN_TM UN, "
        +           "E_BILL_TREE BT, "
        +           "E_KIKIBILL BL "
        +       "WHERE "
        +           "BL.A_BILL_ID = BT.A_BILL_OYA_ID "
        +           "AND "
        +           "BL.A_BILL_ID = UN.A_BILL_ID "
        +           "AND "
        +           "BL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG <> " + EngineFlgConstants.EXIST_COMMON + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG >= " + EngineFlgConstants.NONE + " "
        +           "AND "
        // CWK2-0035PT2 修正開始
        //+           "UN.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' ";
        +           "UN.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' "
        +           "AND "
        +           "BT.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " ";
        // CWK2-0035PT2 修正終了

    /**
     * No.2の抽出条件SQL文です。
     */
    public static final String SQL_2 =
        "SELECT "
        +           "BL.A_BILL_ID "
        +       "FROM "
        +           "E_UNTEN_TM UN, "
        +           "E_KIKIBILL BL, "
        +           "E_BILL_TREE BT "
        +       "WHERE "
        +           "BL.A_BILL_ID = UN.A_BILL_ID "
        +           "AND "
        +           "BL.A_BILL_ID = BT.A_BILL_KO_ID "
        +           "AND "
        +           "BL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG <> " + EngineFlgConstants.EXIST_COMMON + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG >= " + EngineFlgConstants.NONE + " "
        +           "AND "
        // CWK2-0035PT2 修正開始
        //+           "UN.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' ";
        +           "UN.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' "
        +           "AND "
        +           "BT.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " ";
        // CWK2-0035PT2 修正終了


    /**
     * No.3の抽出条件SQL文です。
     */
    public static final String SQL_3 =
        "SELECT "
        +           "BL.A_BILL_ID "
        +       "FROM "
        +           "E_UNTEN_TM UN, "
        +           "E_BILL_TREE BT, "
        +           "E_KIKIBILL BL "
        +       "WHERE "
        +           "BL.A_BILL_ID = UN.A_BILL_ID "
        +           "AND "
        +           "BL.A_BILL_ID = BT.A_BILL_OYA_ID "
        +           "AND "
        +           "BL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG > " + EngineFlgConstants.NONE + " "
        // CWK2-0035PT2 追加開始
        +           "AND "
        +           "BT.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " "
        // CWK2-0035PT2 追加終了
        +       "HAVING SUM(DECODE(UN.A_ENGBATSBT_CD, '" + EngBatSbtCdConstants.ENGINE + "', 1, 0)) = 0 "
        +       "GROUP BY BL.A_BILL_ID ";

    /**
     * No.4の抽出条件SQL文です。
     */
    public static final String SQL_4 =
        "SELECT "
        +           "BL.A_BILL_ID "
        +       "FROM "
        +           "E_UNTEN_TM UN, "
        +           "E_BILL_TREE BT, "
        +           "E_KIKIBILL BL "
        +       "WHERE "
        +           "BL.A_BILL_ID = BT.A_BILL_KO_ID "
        +           "AND "
        +           "BL.A_BILL_ID = UN.A_BILL_ID "
        +           "AND "
        +           "BL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG <> " + EngineFlgConstants.NONE_COMMON + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG >= " + EngineFlgConstants.NONE + " "
        // CWK2-0035PT2 修正開始
        +           "AND "
        +           "BT.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " "
        // CWK2-0035PT2 修正終了
        +       "HAVING SUM(DECODE(UN.A_ENGBATSBT_CD, '" + EngBatSbtCdConstants.ENGINE + "', 1, 0)) = 0 "
        +       "GROUP BY BL.A_BILL_ID ";

    /**
     * No.5の抽出条件SQL文です。
     */
    public static final String SQL_5 =
        "SELECT "
        +           "BL.A_BILL_ID "
        +       "FROM "
        +           "E_UNTEN_TM UN, "
        +           "E_KIKIBILL BL, "
        +           "E_BILL_TREE BTO, "
        +           "E_BILL_TREE BTK "
        +       "WHERE "
        +           "BL.A_BILL_ID = UN.A_BILL_ID "
        +           "AND "
        +           "BL.A_BILL_ID = BTO.A_BILL_OYA_ID(+) "
        +           "AND "
        +           "BL.A_BILL_ID = BTK.A_BILL_KO_ID(+) "
        +           "AND "
        +           "BL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG <> " + EngineFlgConstants.EXIST + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG >= " + EngineFlgConstants.NONE + " "
        +           "AND "
        +           "UN.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' "
        +           "AND "
        +           "BTO.A_BILLTREE_ID IS NULL "
        +           "AND "
        // CWK2-0035PT2 修正開始
        //+           "BTK.A_BILLTREE_ID IS NULL ";
        +           "BTK.A_BILLTREE_ID IS NULL "
        +           "AND "
        +           "BTO.A_MOKTKI_KBN(+) = " + MoktkiKbnCdConstants.ENGINE + " "
        +           "AND "
        +           "BTK.A_MOKTKI_KBN(+) = " + MoktkiKbnCdConstants.ENGINE + " ";
        // CWK2-0035PT2 修正終了

    /**
     * No.6の抽出条件SQL文です。
     */
    public static final String SQL_6 =
        "SELECT "
        +           "BL.A_BILL_ID "
        +       "FROM "
        +           "E_UNTEN_TM UN, "
        +           "E_BILL_TREE BTO, "
        +           "E_BILL_TREE BTK, "
        +           "E_KIKIBILL BL "
        +       "WHERE "
        +           "BL.A_BILL_ID = UN.A_BILL_ID "
        +           "AND "
        +           "BL.A_BILL_ID = BTO.A_BILL_OYA_ID(+) "
        +           "AND "
        +           "BL.A_BILL_ID = BTK.A_BILL_KO_ID(+) "
        +           "AND "
        +           "BL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG > " + EngineFlgConstants.NONE + " "
        +           "AND "
        +           "BTO.A_BILLTREE_ID IS NULL "
        +           "AND "
        +           "BTK.A_BILLTREE_ID IS NULL "
        // CWK2-0035PT2 追加開始
        +           "AND "
        +           "BTO.A_MOKTKI_KBN(+) = " + MoktkiKbnCdConstants.ENGINE + " "
        +           "AND "
        +           "BTK.A_MOKTKI_KBN(+) = " + MoktkiKbnCdConstants.ENGINE + " "
        // CWK2-0035PT2 追加終了
        +       "HAVING SUM(DECODE(UN.A_ENGBATSBT_CD, '" + EngBatSbtCdConstants.ENGINE + "' , 1, 0)) = 0 "
        +       "GROUP BY BL.A_BILL_ID ";

    /**
     * No.7の抽出条件SQL文です。
     */
    public static final String SQL_7 =
        "SELECT "
        +           "BL.A_BILL_ID "
        +       "FROM "
        +           "E_UNTEN_TM UN, "
        +           "E_BILL_TREE BT, "
        +           "E_KIKIBILL BL "
        +       "WHERE "
        +           "BL.A_BILL_ID = BT.A_BILL_OYA_ID "
        +           "AND "
        +           "BL.A_BILL_ID = UN.A_BILL_ID(+) "
        +           "AND "
        +           "BL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG > " + EngineFlgConstants.NONE + " "
        +           "AND "
        // CWK2-0035PT2 修正開始
        //+           "UN.A_SOTI_ID IS NULL ";
        +           "UN.A_SOTI_ID IS NULL "
        +           "AND "
        +           "BT.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " ";
        // CWK2-0035PT2 修正終了


    /**
     * No.8の抽出条件SQL文です。
     */
    public static final String SQL_8 =
        "SELECT "
        +           "BL.A_BILL_ID "
        +       "FROM "
        +           "E_UNTEN_TM UN, "
        +           "E_BILL_TREE BT, "
        +           "E_KIKIBILL BL "
        +       "WHERE "
        +           "BL.A_BILL_ID = BT.A_BILL_KO_ID "
        +           "AND "
        +           "BL.A_BILL_ID = UN.A_BILL_ID(+) "
        +           "AND "
        +           "BL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG <> " + EngineFlgConstants.NONE_COMMON + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG >= " + EngineFlgConstants.NONE + " "
        +           "AND "
        // CWK2-0035PT2 修正開始
        //+           "UN.A_SOTI_ID IS NULL ";
        +           "UN.A_SOTI_ID IS NULL "
        +           "AND "
        +           "BT.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " ";
        // CWK2-0035PT2 修正終了

    /**
     * No.9の抽出条件SQL文です。
     */
    public static final String SQL_9 =
        "SELECT "
        +           "BL.A_BILL_ID "
        +       "FROM "
        +           "E_UNTEN_TM UN, "
        +           "E_BILL_TREE BTO, "
        +           "E_BILL_TREE BTK, "
        +           "E_KIKIBILL BL "
        +       "WHERE "
        +           "BL.A_BILL_ID = BTO.A_BILL_OYA_ID(+) "
        +           "AND "
        +           "BL.A_BILL_ID = BTK.A_BILL_KO_ID(+) "
        +           "AND "
        +           "BL.A_BILL_ID = UN.A_BILL_ID(+) "
        +           "AND "
        +           "BL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +           "AND "
        +           "BL.A_ENGINE_FLG > " + EngineFlgConstants.NONE + " "
        +           "AND "
        +           "UN.A_SOTI_ID IS NULL "
        +           "AND "
        +           "BTO.A_BILLTREE_ID IS NULL "
        +           "AND "
        // CWK2-0035PT2 修正開始
        //+           "BTK.A_BILLTREE_ID IS NULL ";
        +           "BTK.A_BILLTREE_ID IS NULL "
        +           "AND "
        +           "BTO.A_MOKTKI_KBN(+) = " + MoktkiKbnCdConstants.ENGINE + " "
        +           "AND "
        +           "BTK.A_MOKTKI_KBN(+) = " + MoktkiKbnCdConstants.ENGINE + " ";
        // CWK2-0035PT2 修正終了

    /**
     * 共通のEXISTS部です。
     */
    public static final String SQL_EX =
        "AND "
        + "NOT EXISTS (SELECT /*+ INDEX(E_KIKIBILL E_KIKIBILL_N1) */ "
        +     "1 "
        + "FROM "
        +     "E_KIKIBILL "
        + "WHERE "
        +     "A_BILL_ID = KKB.A_BILL_ID "
        +     "AND "
        +     "A_ENGINE_FLG < " + EngineFlgConstants.NONE + " "
        + ") ";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private EngineFlgTargetUtil() {
    }

}

/*
 * $Log: EngineFlgTargetUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
