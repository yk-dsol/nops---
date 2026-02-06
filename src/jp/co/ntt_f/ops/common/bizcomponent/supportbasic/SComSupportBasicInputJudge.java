package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.Timestamp;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報・履歴の登録・更新入力判定のユーティリティクラスです。</p>
 * <p>[詳 細] 対応情報・履歴の登録・更新入力チェックを行います。<BR>
 * チェック内容は対応登録-変更条件表にしたがい行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public class SComSupportBasicInputJudge  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportBasicInputJudge.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応履歴テーブルへのアクセスであることを示します。
     */
    private static final String K_RIREKI_TBL = "R_";

    /**
     * 対応基本テーブルへのアクセスであることを示します。
     */
    private static final String K_BASIC_TBL = "B_";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "対応情報・履歴の登録・更新入力判定";

    /**
     * チェック条件のタイプ.必須入力です。
     * 文字列の場合、nullもしくは空の場合エラー、基本データ型の場合、NULL定数値となる場合エラー
     */
    private static final int A_OO = 1;

    /**
     * チェック条件のタイプ.任意入力です。
     * 特にチェックしません。常にOKです。
     */
    private static final int A_OX = 2;

    /**
     * チェック条件のタイプ.変更不可です。
     * 更新前レコードの値と更新後レコードの値が同じ場合OK、異なる場合NGです。
     */
    private static final int A_XX = 3;

    /**
     * チェック条件のタイプ.監視対象設備相互間のみ変更可です。
     * 更新前レコードの情報区分と更新後レコードの情報区分がともに監視対象の場合OKです。
     */
    private static final int A_ON = 4;

    /**
     * チェック条件のタイプ.監視対象外設備相互間のみ変更可です。
     * 更新前レコードの情報区分と更新後レコードの情報区分がともに監視対象外の場合OKです。
     */
    private static final int A_OF = 5;

    /**
     * チェック条件のタイプ.入力不可です。<BR>
     * 特にチェックしません。常にOKです。
     */
    private static final int A_NI = 6;

    /**
     * 監視対象状態(双方対象外)です。<BR>
     * 更新前レコードの情報区分と更新後レコードの情報区分がともに監視対象外である事をあらわします。
     */
    private static final int MONITOR_OFF = 0;

    /**
     * 監視対象状態(双方対象)です。<BR>
     * 更新前レコードの情報区分と更新後レコードの情報区分がともに監視対象外である事をあらわします。
     */
    private static final int MONITOR_ON = 1;

    /**
     * 監視対象状態(その他)です。<BR>
     * 以下のどちらでもない状態です。<BR>
     * 「更新前レコードの情報区分と更新後レコードの情報区分がともに監視対象」<BR>
     * 「更新前レコードの情報区分と更新後レコードの情報区分がともに監視対象外」<BR>
     */
    private static final int MONITOR_ELSE = 99;

    /**
     * システムエラーメッセージIDです。
     */
    private static final String SYS_ERROR = "CZ00102";

    /**
     * 必須入力項目エラーメッセージIDです。
     */
    private static final String ERROR_INDISPENSABLE = "CF16002";

    /**
     * 変更不可項目エラーメッセージIDです。
     */
    private static final String ERROR_SVRE = "CF16003";

    /**
     * 監視対象設備相互間のみ変更可エラーメッセージIDです。
     */
    private static final String ERROR_MONITORSVRE = "CF16004";

    /**
     * チェックパターンの配列です。
     * [チェックパターン配列][チェック対象項目配列]
     *
     * チェック対象項目配列には以下のように値を設定します。
     * {1項目目のチェック条件のタイプ,
     * 2項目目のチェック条件のタイプ,
     *         .
     *         .
     *         .
     * n項目目のチェック条件のタイプ
     * }
     */
    private static final int[][] C_PB =
        {
            // 対応基本テーブル用
            {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_NI, A_OO, A_NI, A_OO, A_OO, A_OO, A_OX, A_OO, A_OO, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_NI, A_OO, A_NI, A_OO, A_OO, A_OO, A_OX, A_OO, A_OO, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_NI, A_OO, A_NI, A_OO, A_OO, A_OO, A_OX, A_OO, A_OO, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_NI, A_OO, A_NI, A_OO, A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_NI, A_OO, A_NI, A_OO, A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_NI, A_OO, A_NI, A_OO, A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_NI, A_OO, A_NI, A_OO, A_OO, A_OO, A_OX, A_OO, A_OO, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_NI, A_OO, A_NI, A_OO, A_OO, A_OO, A_OX, A_OO, A_OO, A_OX, A_OO, A_OO
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_NI, A_OO, A_NI, A_OO, A_OO, A_OO, A_OX, A_OO, A_OO, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_NI, A_OO, A_NI, A_OO, A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_NI, A_OO, A_NI, A_OO, A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_NI, A_OO, A_NI, A_OO, A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_NI}
            , {A_OO, A_ON, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_OO, A_OX, A_OO, A_OO, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_ON, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_OO, A_OX, A_OO, A_OO, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_ON, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_OO, A_OX, A_OO, A_OO, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}//
            , {A_OO, A_ON, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_OO, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_ON, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_OO, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_ON, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_OO, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_OF, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_OF, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_OF, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_OF, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_ON, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_OO, A_OX, A_OO, A_OO, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_ON, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_OO, A_OX, A_OO, A_OO, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_ON, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_OO, A_OX, A_OO, A_OO, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_ON, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_OO, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_ON, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_OO, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_ON, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_OO, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_OF, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_OF, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_OF, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            , {A_OO, A_OF, A_OO, A_OO, A_OO, A_OX, A_NI, A_OX, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OO, A_OX
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OO, A_OO}
            // 対応履歴テーブル用
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OX, A_OO, A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI
            ,  A_NI, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OX, A_OO, A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI
            ,  A_NI, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OX, A_OO, A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI
            ,  A_NI, A_NI}
            , {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OX, A_OO, A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_OX, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_OX, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_NI, A_NI
            ,  A_NI, A_NI}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
            , {A_OO, A_OO, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI
            ,  A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_NI, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX, A_OX
            ,  A_NI, A_OX}
        };

    /**
     * チェックパターンマップの定義をします。
     * キー：文字列により、チェックパターンを一意に決定します。
     * 値：チェックパターンの配列を1パターン分(チェック対象項目配列)保持します。
     */
    private static final HashMap P_MAP = new HashMap();
    static {
        int i = 0;
        P_MAP.put(K_BASIC_TBL + "INS_BL_MON_ALARM_SYS", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_BL_MON_ALARM_KEIHOEVENT", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_BL_MON_ALARM_CLIENT", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_BL_MON_DECLARATION", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_BL_MON_INQUIRY", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_BL_MON_WORKDISC", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_BL_MOFF_ALARM_CLIENT", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_BL_MOFF_DECLARATION", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_BL_MOFF_INQUIRY", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_BL_MOFF_WORKDISC", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_EXBIZ_MON_ALARM_SYS", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_EXBIZ_MON_ALARM_KEIHOEVENT", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_EXBIZ_MON_ALARM_CLIENT", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_EXBIZ_MON_DECLARATION", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_EXBIZ_MON_INQUIRY", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_EXBIZ_MON_WORKDISC", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_EXBIZ_MOFF_ALARM_CLIENT", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_EXBIZ_MOFF_DECLARATION", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_EXBIZ_MOFF_INQUIRY", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "INS_EXBIZ_MOFF_WORKDISC", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_BL_MON_ALARM_SYS", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_BL_MON_ALARM_KEIHOEVENT", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_BL_MON_ALARM_CLIENT", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_BL_MON_DECLARATION", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_BL_MON_INQUIRY", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_BL_MON_WORKDISC", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_BL_MOFF_ALARM_CLIENT", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_BL_MOFF_DECLARATION", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_BL_MOFF_INQUIRY", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_BL_MOFF_WORKDISC", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_EXBIZ_MON_ALARM_SYS", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_EXBIZ_MON_ALARM_KEIHOEVENT", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_EXBIZ_MON_ALARM_CLIENT", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_EXBIZ_MON_DECLARATION", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_EXBIZ_MON_INQUIRY", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_EXBIZ_MON_WORKDISC", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_EXBIZ_MOFF_ALARM_CLIENT", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_EXBIZ_MOFF_DECLARATION", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_EXBIZ_MOFF_INQUIRY", C_PB[ i++ ]);
        P_MAP.put(K_BASIC_TBL + "UPD_EXBIZ_MOFF_WORKDISC", C_PB[ i++ ]);

        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_ALARMGEN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_ALARMREST", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_ALARMCONFIRM", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_INFOAUTO", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_ZEROREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_ENDREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_CSTREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_INFOREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_INFOPUBLISH", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_RUNREQ", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_DENREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_MREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_RUN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_ENTER", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_EXIT", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_SYURI", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_RECOVERYT", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_RECOVERY", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_FINI", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_INQUIRY", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_DECLARATION", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_WORKDISC", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HANDELSE_ELSE", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_ALARMGEN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_ALARMREST", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_ALARMCONFIRM", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_INFOAUTO", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_ZEROREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_ENDREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_CSTREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_INFOREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_INFOPUBLISH", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_RUNREQ", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_DENREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_MREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_RUN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_ENTER", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_EXIT", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_SYURI", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_RECOVERYT", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_RECOVERY", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_FINI", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_INQUIRY", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_DECLARATION", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_WORKDISC", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HANDELSE_ELSE", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_ALARMGEN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_ALARMREST", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_ALARMCONFIRM", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_INFOAUTO", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_ZEROREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_ENDREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_CSTREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_INFOREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_INFOPUBLISH", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_RUNREQ", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_DENREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_MREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_RUN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_ENTER", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_EXIT", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_SYURI", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_RECOVERYT", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_RECOVERY", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_FINI", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_INQUIRY", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_DECLARATION", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_WORKDISC", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "INS_HAND_ELSE", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_ALARMGEN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_ALARMREST", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_ALARMCONFIRM", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_INFOAUTO", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_ZEROREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_ENDREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_CSTREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_INFOREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_INFOPUBLISH", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_RUNREQ", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_DENREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_MREN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_RUN", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_ENTER", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_EXIT", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_SYURI", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_RECOVERYT", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_RECOVERY", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_FINI", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_INQUIRY", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_DECLARATION", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_WORKDISC", C_PB[ i++ ]);
        P_MAP.put(K_RIREKI_TBL + "UPD_HAND_ELSE", C_PB[ i++ ]);

    }

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComSupportBasicInputJudge.class);

    /**
     * <p>[概 要] 登録・更新時の入力チェックを行います。(対応基本TBL,対応履歴TBLへのアクセス時)を制御します。</p>
     * <p>[詳 細] 入力チェックでエラーがあった場合、BOにエラーメッセージを設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fbo 更新前の状態を保持したＢＯ
     * @param bo 更新する状態を保持したＢＯ
     * @param upChekInt 更新時の情報区分チェック判断用（upChekInt 0：入力チェック 1: 更新時業務チェック）
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    public static void inputJudge(SComSupportBasicEntryBO fbo, SComSupportBasicEntryBO bo, int upChekInt)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 処理の流れの概要は以下となります。
        // 1:約120あるチェックパターンを決定します。チェックパターンはキー文字列として取得します。
        // 2:チェックパターンの情報を取得するためのインデックスを取得します。
        //   チェックパターンマップから1で取得したキーを引数にして取得します。
        // 3:チェックパターンの情報を取得します。
        //   チェックパターンの配列から[2で取得したインデックス]番目のパターンを取得します。
        // 4:3で取得したチェックパターンを用いて各項目のチェックを実行します。
        // 以上。

        if (MHH.isDebug()) {
            MHH.debug("■対応情報・履歴の登録・更新入力判定BC START");
        }

        // チェックパターンを決定します。
        String key = patternJudge(bo);
        if (MHH.isDebug()) {
            MHH.debug("■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■");
            MHH.debug("条件のパターン :  " + key);
            MHH.debug("■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■");
        }
        // 更新前の情報が入力されていない場合、登録処理である。そのため仮のインスタンスを生成しておく。
        if (fbo == null) {
            fbo = new SComSupportBasicEntryBO();
        }

        // チェック対象項目配列を取得する。
        int[] items = null;
        items = (int[])P_MAP.get(key);

        if (items == null) {
            // チェック対象項目配列を取得できなかった場合処理を終了する。
            if (MHH.isDebug()) {
                MHH.debug("■どのチェックパターンにも当てはまりませんでした。");
            }
            bo.setProcessResult(ProcessResultConstants.ERROR);
            bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DATA_NONE);
            bo.setDialogMessageId(SYS_ERROR);
            bo.setDialogMessage(MessageHandlerUtil.getMessage(SYS_ERROR));
            return;
        }

        // 監視対象の状態を判定します。
        int monitorSt = MONITOR_ELSE; // 監視対象の状態
        if ((JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()
                || JohoKbnCdConstants.EXBIZ_MONITOR_ON == bo.getJohokbnCd())
            && ((JohoKbnCdConstants.BL_MONITOR_ON == fbo.getJohokbnCd()
                || JohoKbnCdConstants.EXBIZ_MONITOR_ON == fbo.getJohokbnCd()))) {
            monitorSt = MONITOR_ON; // 双方監視対象であると判定した。
        } else if ((JohoKbnCdConstants.BL_MONITOR_OFF == bo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_OFF == bo.getJohokbnCd())
                && (JohoKbnCdConstants.BL_MONITOR_OFF == fbo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_OFF == fbo.getJohokbnCd())) {
            monitorSt = MONITOR_OFF; // 双方監視対象外であると判定した。
        }

        int index = 0; // 次の項目へ移動するためのインデックス
        if (key.startsWith(K_BASIC_TBL)) {
            // 対応基本の入力チェックを行う。
            chk("対応優先度", fbo.getTaiouYusenCd(), bo.getTaiouYusenCd(), items[index++], monitorSt, bo, upChekInt); // 対応優先度
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("情報区分", fbo.getJohokbnCd(), bo.getJohokbnCd(), items[index++], monitorSt, bo, upChekInt); // 情報区分
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("情報種別", fbo.getJohosbtCd(), bo.getJohosbtCd(), items[index++], monitorSt, bo, upChekInt); // 情報種別
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("エリア", fbo.getSitenCd(), bo.getSitenCd(), items[index++], monitorSt, bo, upChekInt); // エリア
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("県域", fbo.getEigyoCd(), bo.getEigyoCd(), items[index++], monitorSt, bo, upChekInt); // 県域
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("サービスセンタ", fbo.getScCd(), bo.getScCd(), items[index++], monitorSt, bo, upChekInt); // サービスセンタ
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            index++; // ビルよみがな
            if (JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_ON == bo.getJohokbnCd()) {
                chk("ビルID", fbo.getBillId(), bo.getBillId(), items[index++], monitorSt, bo, upChekInt); // ビルID
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            } else {
                chk("ビル名称", fbo.getBillNm(), bo.getBillNm(), items[index++], monitorSt, bo, upChekInt); // ビル名称
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            }
            // 特定作業は必須ではない
            index++;
            if (JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_ON == bo.getJohokbnCd()) {
                chk("フロアＣＤ", fbo.getFloorCd(), bo.getFloorCd(), items[index++], monitorSt, bo, upChekInt); // フロアＣＤ
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            } else {
                chk("フロア名称", fbo.getFloorNm(), bo.getFloorNm(), items[index++], monitorSt, bo, upChekInt); // フロア名称
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            }

            if (JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_ON == bo.getJohokbnCd()) {
                chk("設備・号器", fbo.getSotiId(), bo.getSotiId(), items[index++], monitorSt, bo, upChekInt); // 監視装置ＩＤ
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            } else {
                chk("設備・号器", fbo.getTaiouSotNm(), bo.getTaiouSotNm(), items[index++], monitorSt, bo, upChekInt); // 対応装置名称
                chk("設備・号器", fbo.getGoki(), bo.getGoki(), items[index], monitorSt, bo, upChekInt); // 号器
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            }

            if (JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_ON == bo.getJohokbnCd()) {
                chk("資産管理会社", fbo.getSisnkaiSoCd(), bo.getSisnkaiSoCd(), items[index++], monitorSt, bo, upChekInt); // 資産管理会社CD
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            } else {
                chk("資産管理会社", fbo.getSisnkaiTaNm(), bo.getSisnkaiTaNm(), items[index++], monitorSt, bo, upChekInt); // 資産管理会社名称
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            }
            if (JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_ON == bo.getJohokbnCd()) {
                chk("資産管理事業所CD", fbo.getSisnjgshCd(), bo.getSisnjgshCd(), items[index++], monitorSt, bo, upChekInt); // 資産管理事業所CD
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            } else {
                chk("資産管理事業所名称", fbo.getSisnjgshNm(), bo.getSisnjgshNm(), items[index++], monitorSt, bo, upChekInt); // 資産管理事業所名称
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            }
            chk("警報種別", fbo.getKeihousbtCd(), bo.getKeihousbtCd(), items[index], monitorSt, bo, upChekInt); // 警報種別
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報種別名称", fbo.getKeihousbtNm(), bo.getKeihousbtNm(), items[index++], monitorSt, bo, upChekInt); // 警報種別名称
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報内容", fbo.getKeihouNm(), bo.getKeihouNm(), items[index++], monitorSt, bo, upChekInt); // 警報内容
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応分類", fbo.getTaioubunruiCd(), bo.getTaioubunruiCd(), items[index++], monitorSt, bo, upChekInt); // 対応分類
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報発生", fbo.getHatuDt(), bo.getHatuDt(), items[index++], monitorSt, bo, upChekInt); // 警報発生
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報復旧", fbo.getHukuDt(), bo.getHukuDt(), items[index++], monitorSt, bo, upChekInt); // 警報復旧
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            index++; // ０報連絡
            index++; // 電力会社連絡
            index++; // 駆付け要請
            index++; // 駆付け
            index++; // 修理・措置
            index++; // 終報連絡
            index++; // 最終検査
            index++; // 記事
            chk("停電原因", fbo.getTidenGain(), bo.getTidenGain(), items[index++], monitorSt, bo, upChekInt); // 停電原因
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("集計区分", fbo.getSyukeiKbn(), bo.getSyukeiKbn(), items[index++], monitorSt, bo, upChekInt); // 集計区分
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            index++; // 故障カード
            index++; // メーカ公開
            index++; // 対応開始日時
            index++; // 対応開始者
            index++; // 対応終了日時
            index++; // 対応終了者
            chk("対応発行者", fbo.getTaiouHakkouNm(), bo.getTaiouHakkouNm(), items[index++], monitorSt, bo, upChekInt); // 対応発行者
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }

            if (bo.getTaiouJyoutai() == TaiouJyoutaiCdConstants.FIN) {
                chk("対応完了者", fbo.getTaiouEndNm(), bo.getTaiouEndNm(), items[index++], monitorSt, bo, upChekInt); // 対応完了者
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            } else {
               index++;
            }

        } else {
            // 対応履歴の入力チェックを行う。
            chk("日時", fbo.getTaiouMdt(), bo.getTaiouMdt(), items[index++], monitorSt, bo, upChekInt); // 日時
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応区分", fbo.getTaiouKbn(), bo.getTaiouKbn(), items[index++], monitorSt, bo, upChekInt); // 対応区分
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("エリア", fbo.getSitenCd(), bo.getSitenCd(), items[index++], monitorSt, bo, upChekInt); // エリア
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("県域", fbo.getEigyoCd(), bo.getEigyoCd(), items[index++], monitorSt, bo, upChekInt); // 県域
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("サービスセンタ", fbo.getScCd(), bo.getScCd(), items[index++], monitorSt, bo, upChekInt); // サービスセンタ
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("ビル", fbo.getBillId(), bo.getBillId(), items[index++], monitorSt, bo, upChekInt); // ビル
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("フロア", fbo.getFloorCd(), bo.getFloorCd(), items[index++], monitorSt, bo, upChekInt); // フロア
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            if (bo.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON
                    || bo.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_OFF) {
                if (JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()) {
                    chk("設備・号器", fbo.getSotiId(), bo.getSotiId(), items[index++], monitorSt, bo, upChekInt); // 監視装置ＩＤ
                    if (bo.getDialogMessageId() != null) {
                        return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                     }
                } else {
                    chk("設備・号器", fbo.getTaiouSotNm(), bo.getTaiouSotNm(), items[index++], monitorSt, bo, upChekInt); // 対応装置名称
                    if (bo.getDialogMessageId() != null) {
                        return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                    }
                    chk("設備・号器", fbo.getGoki(), bo.getGoki(), items[index], monitorSt, bo, upChekInt); // 号器
                    if (bo.getDialogMessageId() != null) {
                        return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                    }
                }
            }

            chk("資産管理会社", fbo.getSisnkaiSoCd(), bo.getSisnkaiSoCd(), items[index++], monitorSt, bo, upChekInt); // 資産管理会社
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("資産管理事業所", fbo.getSisnjgshCd(), bo.getSisnjgshCd(), items[index++], monitorSt, bo, upChekInt); // 資産管理事業所
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報種別", fbo.getKeihousbtCd(), bo.getKeihousbtCd(), items[index], monitorSt, bo, upChekInt); // 警報種別
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報種別名称", fbo.getKeihousbtNm(), bo.getKeihousbtNm(), items[index++], monitorSt, bo, upChekInt); // 警報種別名称
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報内容", fbo.getKeihouNm(), bo.getKeihouNm(), items[index++], monitorSt, bo, upChekInt); // 警報内容
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("発生／復旧", fbo.getHeHuFlg(), bo.getHeHuFlg(), items[index++], monitorSt, bo, upChekInt); // 発生／復旧
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応分類", fbo.getTaioubunruiCd(), bo.getTaioubunruiCd(), items[index++], monitorSt, bo, upChekInt); // 対応分類
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            // 計測情報
            chk("計測情報", fbo.getKeihoKeisokutiGrpId(), bo.getKeihoKeisokutiGrpId(), items[index++], monitorSt, bo, upChekInt);
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("診断情報", fbo.getShindanG(), bo.getShindanG(), items[index++], monitorSt, bo, upChekInt); // 診断情報
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("他ビル共有", "", "", items[index++], monitorSt, bo, upChekInt); //他ビル共有
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("ＲＥ試験中", fbo.getResikenFlg(), bo.getResikenFlg(), items[index++], monitorSt, bo, upChekInt); // ＲＥ試験中
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("設備試験中", "", "", items[index++], monitorSt, bo, upChekInt); // 設備試験中
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("工事中", "", "", items[index++], monitorSt, bo, upChekInt); // 工事中
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報マスク", fbo.getKeihoMskFlg(), bo.getKeihoMskFlg(), items[index++], monitorSt, bo, upChekInt); // 警報マスク
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("停電マスク", fbo.getTidenmskFlg(), bo.getTidenmskFlg(), items[index++], monitorSt, bo, upChekInt); // 停電マスク
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("遠隔試験マスク", fbo.getEnsikenFlg(), bo.getEnsikenFlg(), items[index++], monitorSt, bo, upChekInt); // 遠隔試験マスク
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("放電中マスク", fbo.getHoudenFlg(), bo.getHoudenFlg(), items[index++], monitorSt, bo, upChekInt); // 放電中マスク
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("通信異常マスク", fbo.getTushincFlg(), bo.getTushincFlg(), items[index++], monitorSt, bo, upChekInt); // 通信異常マスク
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応先（会社名）", fbo.getTaiouEndKnm(), bo.getTaiouEndKnm(), items[index++], monitorSt, bo, upChekInt); // 対応先（会社名）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応先（部署名）", fbo.getTaiouEndBnm(), bo.getTaiouEndBnm(), items[index++], monitorSt, bo, upChekInt); // 対応先（部署名）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応先（担当者名）", fbo.getTaiouEndNm(), bo.getTaiouEndNm(), items[index++], monitorSt, bo, upChekInt); //対応先（担当者名）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応先（連絡番号）", "", "", items[index++], monitorSt, bo, upChekInt); // 対応先（連絡番号）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("連絡方向", fbo.getRenrakuDom(), bo.getRenrakuDom(), items[index++], monitorSt, bo, upChekInt); // 連絡方向
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応元（会社名）", fbo.getTaiouHakkouKnm(), bo.getTaiouHakkouKnm(), items[index++], monitorSt, bo, upChekInt); // 対応元（会社名）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応元（部署名）", fbo.getTaiouHakkouBnm(), bo.getTaiouHakkouBnm(), items[index++], monitorSt, bo, upChekInt); // 対応元（部署名）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応元（担当者名）", fbo.getTaiouHakkouNm(), bo.getTaiouHakkouNm(), items[index++], monitorSt, bo, upChekInt); // 対応元（担当者名）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応内容", fbo.getTaiouNaiyo(), bo.getTaiouNaiyo(), items[index++], monitorSt, bo, upChekInt); // 対応内容
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("連絡手段", fbo.getRenrakuSCd(), bo.getRenrakuSCd(), items[index++], monitorSt, bo, upChekInt); // 連絡手段
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("連絡結果", fbo.getRenrakuKeka(), bo.getRenrakuKeka(), items[index++], monitorSt, bo, upChekInt); // 連絡結果
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("メール受領確認日時", fbo.getAudiJryoDt(), bo.getAudiJryoDt(), items[index++], monitorSt, bo, upChekInt); // メール受領確認日時
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            index++;
        }
    }

    /**
     * <p>[概 要] 登録・更新時の入力チェックを行います（画面１の時）。</p>
     * <p>[詳 細] 入力チェックでエラーがあった場合、BOにエラーメッセージを設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fbo 更新前の状態を保持したＢＯ
     * @param bo 更新する状態を保持したＢＯ
     * @param upChekInt 更新時の情報区分チェック判断用（upChekInt 0：入力チェック 1: 更新時業務チェック）
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    public static void cl1InputJudge(SComSupportBasicEntryBO fbo, SComSupportBasicEntryBO bo, int upChekInt)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 処理の流れの概要は以下となります。
        // 1:約120あるチェックパターンを決定します。チェックパターンはキー文字列として取得します。
        // 2:チェックパターンの情報を取得するためのインデックスを取得します。
        //   チェックパターンマップから1で取得したキーを引数にして取得します。
        // 3:チェックパターンの情報を取得します。
        //   チェックパターンの配列から[2で取得したインデックス]番目のパターンを取得します。
        // 4:3で取得したチェックパターンを用いて各項目のチェックを実行します。
        // 以上。

        if (MHH.isDebug()) {
            MHH.debug("■対応情報・履歴の登録・更新入力判定BC START");
        }

        // チェックパターンを決定します。
        String key = patternJudge(bo);
        if (MHH.isDebug()) {
            MHH.debug("■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■");
            MHH.debug("条件のパターン :  " + key);
            MHH.debug("■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■");
        }
        // 更新前の情報が入力されていない場合、登録処理である。そのため仮のインスタンスを生成しておく。
        if (fbo == null) {
            fbo = new SComSupportBasicEntryBO();
        }

        // チェック対象項目配列を取得する。
        int[] items = null;
        items = (int[])P_MAP.get(key);

        if (items == null) {
            // チェック対象項目配列を取得できなかった場合処理を終了する。
            if (MHH.isDebug()) {
                MHH.debug("■どのチェックパターンにも当てはまりませんでした。");
            }
            throw new EscapeBusinessComponentException();
        }

        // 監視対象の状態を判定します。
        int monitorSt = MONITOR_ELSE; // 監視対象の状態
        if ((JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()
                || JohoKbnCdConstants.EXBIZ_MONITOR_ON == bo.getJohokbnCd())
            && ((JohoKbnCdConstants.BL_MONITOR_ON == fbo.getJohokbnCd()
                || JohoKbnCdConstants.EXBIZ_MONITOR_ON == fbo.getJohokbnCd()))) {
            monitorSt = MONITOR_ON; // 双方監視対象であると判定した。
        } else if ((JohoKbnCdConstants.BL_MONITOR_OFF == bo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_OFF == bo.getJohokbnCd())
                && (JohoKbnCdConstants.BL_MONITOR_OFF == fbo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_OFF == fbo.getJohokbnCd())) {
            monitorSt = MONITOR_OFF; // 双方監視対象外であると判定した。
        }

        int index = 0; // 次の項目へ移動するためのインデックス
        if (key.startsWith(K_BASIC_TBL)) {
            // 対応基本の入力チェックを行う。
            chk("対応優先度", fbo.getTaiouYusenCd(), bo.getTaiouYusenCd(), items[index++], monitorSt, bo, upChekInt); // 対応優先度
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("情報区分", fbo.getJohokbnCd(), bo.getJohokbnCd(), items[index++], monitorSt, bo, upChekInt); // 情報区分
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("情報種別", fbo.getJohosbtCd(), bo.getJohosbtCd(), items[index++], monitorSt, bo, upChekInt); // 情報種別
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("エリア", fbo.getSitenCd(), bo.getSitenCd(), items[index++], monitorSt, bo, upChekInt); // エリア
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("県域", fbo.getEigyoCd(), bo.getEigyoCd(), items[index++], monitorSt, bo, upChekInt); // 県域
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("サービスセンタ", fbo.getScCd(), bo.getScCd(), items[index++], monitorSt, bo, upChekInt); // サービスセンタ
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            index++; // ビルよみがな
            if (JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_ON == bo.getJohokbnCd()) {
                chk("ビルID", fbo.getBillId(), bo.getBillId(), items[index++], monitorSt, bo, upChekInt); // ビルID
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            } else {
                chk("ビル名称", fbo.getBillNm(), bo.getBillNm(), items[index++], monitorSt, bo, upChekInt); // ビル名称
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            }
            //特定作業は必須ではない
            chk("特定作業", fbo.getTokuteiOnFlg(), bo.getTokuteiOnFlg(), items[index++], monitorSt, bo, upChekInt); // 特定作業
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            if (JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_ON == bo.getJohokbnCd()) {
                chk("フロアＣＤ", fbo.getFloorCd(), bo.getFloorCd(), items[index++], monitorSt, bo, upChekInt); // フロアＣＤ
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            } else {
                chk("フロア名称", fbo.getFloorNm(), bo.getFloorNm(), items[index++], monitorSt, bo, upChekInt); // フロア名称
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            }

            if (JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_ON == bo.getJohokbnCd()) {
                chk("設備・号器", fbo.getSotiId(), bo.getSotiId(), items[index++], monitorSt, bo, upChekInt); // 監視装置ＩＤ
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            } else {
                chk("設備・号器", fbo.getTaiouSotNm(), bo.getTaiouSotNm(), items[index++], monitorSt, bo, upChekInt); // 対応装置名称
                chk("設備・号器", fbo.getGoki(), bo.getGoki(), items[index], monitorSt, bo, upChekInt); // 号器
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            }

            if (JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_ON == bo.getJohokbnCd()) {
                chk("資産管理会社", fbo.getSisnkaiSoCd(), bo.getSisnkaiSoCd(), items[index++], monitorSt, bo, upChekInt); // 資産管理会社CD
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            } else {
                chk("資産管理会社", fbo.getSisnkaiTaNm(), bo.getSisnkaiTaNm(), items[index++], monitorSt, bo, upChekInt); // 資産管理会社名称
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            }
            if (JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()
                    || JohoKbnCdConstants.EXBIZ_MONITOR_ON == bo.getJohokbnCd()) {
                chk("資産管理事業所CD", fbo.getSisnjgshCd(), bo.getSisnjgshCd(), items[index++], monitorSt, bo, upChekInt); // 資産管理事業所CD
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            } else {
                chk("資産管理事業所名称", fbo.getSisnjgshNm(), bo.getSisnjgshNm(), items[index++], monitorSt, bo, upChekInt); // 資産管理事業所名称
                if (bo.getDialogMessageId() != null) {
                    return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                }
            }
            chk("警報種別", fbo.getKeihousbtCd(), bo.getKeihousbtCd(), items[index], monitorSt, bo, upChekInt); // 警報種別
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報種別名称", fbo.getKeihousbtNm(), bo.getKeihousbtNm(), items[index++], monitorSt, bo, upChekInt); // 警報種別名称
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報内容", fbo.getKeihouNm(), bo.getKeihouNm(), items[index++], monitorSt, bo, upChekInt); // 警報内容
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応分類", fbo.getTaioubunruiCd(), bo.getTaioubunruiCd(), items[index++], monitorSt, bo, upChekInt); // 対応分類
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報発生", fbo.getHatuDt(), bo.getHatuDt(), items[index++], monitorSt, bo, upChekInt); // 警報発生
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報復旧", fbo.getHukuDt(), bo.getHukuDt(), items[index++], monitorSt, bo, upChekInt); // 警報復旧
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
        } else {
            // 対応履歴の入力チェックを行う。
            chk("日時", fbo.getHukuDt(), bo.getHukuDt(), items[index++], monitorSt, bo, upChekInt); // 日時
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応区分", fbo.getTaiouKbn(), bo.getTaiouKbn(), items[index++], monitorSt, bo, upChekInt); // 対応区分
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("エリア", fbo.getSitenCd(), bo.getSitenCd(), items[index++], monitorSt, bo, upChekInt); // エリア
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("県域", fbo.getEigyoCd(), bo.getEigyoCd(), items[index++], monitorSt, bo, upChekInt); // 県域
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("サービスセンタ", fbo.getScCd(), bo.getScCd(), items[index++], monitorSt, bo, upChekInt); // サービスセンタ
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("ビル", fbo.getBillId(), bo.getBillId(), items[index++], monitorSt, bo, upChekInt); // ビル
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("フロア", fbo.getFloorCd(), bo.getFloorCd(), items[index++], monitorSt, bo, upChekInt); // フロア
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            if (bo.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON
                    || bo.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_OFF) {
                if (JohoKbnCdConstants.BL_MONITOR_ON == bo.getJohokbnCd()) {
                    chk("設備・号器", fbo.getSotiId(), bo.getSotiId(), items[index++], monitorSt, bo, upChekInt); // 監視装置ＩＤ
                    if (bo.getDialogMessageId() != null) {
                        return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                     }
                } else {
                    chk("設備・号器", fbo.getTaiouSotNm(), bo.getTaiouSotNm(), items[index++], monitorSt, bo, upChekInt); // 対応装置名称
                    if (bo.getDialogMessageId() != null) {
                        return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                    }
                    chk("設備・号器", fbo.getGoki(), bo.getGoki(), items[index], monitorSt, bo, upChekInt); // 号器
                    if (bo.getDialogMessageId() != null) {
                        return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
                    }
                }
            }

            chk("資産管理会社", fbo.getSisnkaiSoCd(), bo.getSisnkaiSoCd(), items[index++], monitorSt, bo, upChekInt); // 資産管理会社
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("資産管理事業所", fbo.getSisnjgshCd(), bo.getSisnjgshCd(), items[index++], monitorSt, bo, upChekInt); // 資産管理事業所
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報種別", fbo.getKeihousbtCd(), bo.getKeihousbtCd(), items[index], monitorSt, bo, upChekInt); // 警報種別
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報種別名称", fbo.getKeihousbtNm(), bo.getKeihousbtNm(), items[index++], monitorSt, bo, upChekInt); // 警報種別名称
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報内容", fbo.getKeihouCd(), bo.getKeihouCd(), items[index++], monitorSt, bo, upChekInt); // 警報内容
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("発生／復旧", fbo.getHeHuFlg(), bo.getHeHuFlg(), items[index++], monitorSt, bo, upChekInt); // 発生／復旧
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応分類", fbo.getTaioubunruiCd(), bo.getTaioubunruiCd(), items[index++], monitorSt, bo, upChekInt); // 対応分類
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            // 計測情報
            chk("計測情報", fbo.getKeihoKeisokutiGrpId(), bo.getKeihoKeisokutiGrpId(), items[index++], monitorSt, bo, upChekInt);
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("診断情報", fbo.getShindanG(), bo.getShindanG(), items[index++], monitorSt, bo, upChekInt); // 診断情報
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("他ビル共有", "", "", items[index++], monitorSt, bo, upChekInt); //他ビル共有
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("ＲＥ試験中", fbo.getResikenFlg(), bo.getResikenFlg(), items[index++], monitorSt, bo, upChekInt); // ＲＥ試験中
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("設備試験中", "", "", items[index++], monitorSt, bo, upChekInt); // 設備試験中
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("工事中", "", "", items[index++], monitorSt, bo, upChekInt); // 工事中
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("警報マスク", fbo.getKeihoMskFlg(), bo.getKeihoMskFlg(), items[index++], monitorSt, bo, upChekInt); // 警報マスク
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("停電マスク", fbo.getTidenmskFlg(), bo.getTidenmskFlg(), items[index++], monitorSt, bo, upChekInt); // 停電マスク
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("遠隔試験マスク", fbo.getEnsikenFlg(), bo.getEnsikenFlg(), items[index++], monitorSt, bo, upChekInt); // 遠隔試験マスク
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("放電中マスク", fbo.getHoudenFlg(), bo.getHoudenFlg(), items[index++], monitorSt, bo, upChekInt); // 放電中マスク
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("通信異常マスク", fbo.getTushincFlg(), bo.getTushincFlg(), items[index++], monitorSt, bo, upChekInt); // 通信異常マスク
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応先（会社名）", fbo.getTaiouEndKnm(), bo.getTaiouEndKnm(), items[index++], monitorSt, bo, upChekInt); // 対応先（会社名）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応先（部署名）", fbo.getTaiouEndBnm(), bo.getTaiouEndBnm(), items[index++], monitorSt, bo, upChekInt); // 対応先（部署名）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応先（担当者名）", fbo.getTaiouEndNm(), bo.getTaiouEndNm(), items[index++], monitorSt, bo, upChekInt); //対応先（担当者名）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応先（連絡番号）", "", "", items[index++], monitorSt, bo, upChekInt); // 対応先（連絡番号）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("連絡方向", fbo.getRenrakuDom(), bo.getRenrakuDom(), items[index++], monitorSt, bo, upChekInt); // 連絡方向
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応元（会社名）", fbo.getTaiouHakkouKnm(), bo.getTaiouHakkouKnm(), items[index++], monitorSt, bo, upChekInt); // 対応元（会社名）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応元（部署名）", fbo.getTaiouHakkouBnm(), bo.getTaiouHakkouBnm(), items[index++], monitorSt, bo, upChekInt); // 対応元（部署名）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応元（担当者名）", fbo.getTaiouHakkouNm(), bo.getTaiouHakkouNm(), items[index++], monitorSt, bo, upChekInt); // 対応元（担当者名）
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("対応内容", fbo.getTaiouNaiyo(), bo.getTaiouNaiyo(), items[index++], monitorSt, bo, upChekInt); // 対応内容
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("連絡手段", fbo.getRenrakuSCd(), bo.getRenrakuSCd(), items[index++], monitorSt, bo, upChekInt); // 連絡手段
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("連絡結果", fbo.getRenrakuKeka(), bo.getRenrakuKeka(), items[index++], monitorSt, bo, upChekInt); // 連絡結果
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            chk("メール受領確認日時", fbo.getAudiJryoDt(), bo.getAudiJryoDt(), items[index++], monitorSt, bo, upChekInt); // メール受領確認日時
            if (bo.getDialogMessageId() != null) {
                return; // 入力チェックにてエラーを検出した場合は、処理を抜ける。
            }
            index++;
        }
    }

    /**
     * <p>[概 要] Timestamp型の項目をチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 対象の名
     * @param fparam 変更前の値
     * @param param 変更後の値（チェック対象）
     * @param bo エラーメッセージを設定するBO
     * @param cond チェック条件
     * @param monSt 監視対象の状態
     * @param upChekInt 更新時の情報区分チェック判断用（upChekInt 0：入力チェック 1: 更新時業務チェック）
     */
    private static void chk(String items, Timestamp fparam, Timestamp param, int cond
            , int monSt, SComSupportBasicEntryBO bo, int upChekInt) {

        switch (cond) {
            case A_OO:
                if (param == null) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "は必須入力項目です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_INDISPENSABLE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                }
                break;
            case A_OX:
                // 特にチェックしません。常にOKです。
                break;
            case A_XX:
                //******************【追加5月10日】*********************
                // 入力チェックを行います。
                if (upChekInt == 0) {
                    //NULL定数値となる場合エラー
                    if (param == null) {
                        if (MHH.isDebug()) {
                            MHH.debug(items + "は必須入力項目です。");
                        }

                        bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                        bo.setDialogMessageId(ERROR_INDISPENSABLE);
                        bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                    }
                    break;
                }
                //*********************************************************
                // 更新前レコードの値と更新後レコードの値が同じ場合OK、異なる場合NGです。
                if (param.compareTo(fparam) != 0) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "は変更不可です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_SVRE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_SVRE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SVRE);
                }
                break;
            case A_ON:
                //******************【追加5月10日】*********************
                // 入力チェックを行います。
                if (upChekInt == 0) {
                    //NULL定数値となる場合エラー
                    if (param == null) {
                        if (MHH.isDebug()) {
                            MHH.debug(items + "は必須入力項目です。");
                        }

                        bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                        bo.setDialogMessageId(ERROR_INDISPENSABLE);
                        bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                    }
                    break;
                }
                //*********************************************************
                // 相互監視対象外ではない、よってエラー
                if (monSt != MONITOR_ON) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "監視対象設備相互間のみ変更可です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_MONITORSVRE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_MONITORSVRE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SVRE);
                }
                break;
            case A_OF:
                //******************【追加5月10日】*********************
                // 入力チェックを行います。
                if (upChekInt == 0) {
                    //NULL定数値となる場合エラー
                    if (param == null) {
                        if (MHH.isDebug()) {
                            MHH.debug(items + "は必須入力項目です。");
                        }

                        bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                        bo.setDialogMessageId(ERROR_INDISPENSABLE);
                        bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                    }
                    break;
                }
                //*********************************************************
                // 更新前レコードの情報区分と更新後レコードの情報区分がともに監視対象外の場合OKです。
                if (monSt != MONITOR_OFF) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "監視対象外設備相互間のみ変更可です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_MONITORSVRE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_MONITORSVRE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SVRE);
                }
                break;
            default:
                break;
        }
    }

    /**
     * <p>[概 要] String型の項目をチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 対象の名
     * @param fparam 変更前の値
     * @param param 変更後の値（チェック対象）
     * @param bo エラーメッセージを設定するBO
     * @param cond チェック条件
     * @param monSt 監視対象の状態
     * @param upChekInt 更新時の情報区分チェック判断用（upChekInt 0：入力チェック 1: 更新時業務チェック）
     */
    private static void chk(String items, String fparam, String param
            , int cond, int monSt, SComSupportBasicEntryBO bo, int upChekInt) {

        switch (cond) {
            case A_OO:
                // 文字列の場合、nullもしくは空の場合エラー、基本データ型の場合、NULL定数値となる場合エラー
                if (param == null || "".equals(param)) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "は必須入力項目です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_INDISPENSABLE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                }
                break;
            case A_OX:
                // 特にチェックしません。常にOKです。
                break;
            case A_XX:
                // ******************【追加5月10日】*********************
                // 入力チェックを行います。
                if (upChekInt == 0) {
                    //NULL定数値となる場合エラー
                    if (param == null || "".equals(param)) {
                        if (MHH.isDebug()) {
                            MHH.debug(items + "は必須入力項目です。");
                        }

                        bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                        bo.setDialogMessageId(ERROR_INDISPENSABLE);
                        bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                    }
                    break;
                }
                //*********************************************************
                // 更新前レコードの値と更新後レコードの値が同じ場合OK、異なる場合NGです。
                if (!param.trim().equals(fparam.trim())) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "は変更不可です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_SVRE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_SVRE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SVRE);
                }
                break;
            case A_ON:
                //******************【追加5月10日】*********************
                // 入力チェックを行います。
                if (upChekInt == 0) {
                    //NULL定数値となる場合エラー
                    if (param == null || "".equals(param)) {
                        if (MHH.isDebug()) {
                            MHH.debug(items + "は必須入力項目です。");
                        }

                        bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                        bo.setDialogMessageId(ERROR_INDISPENSABLE);
                        bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                    }
                    break;
                }
                //*********************************************************

                // 更新前レコードの情報区分と更新後レコードの情報区分がともに監視対象の場合OKです。
                if (monSt != MONITOR_ON) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "監視対象設備相互間のみ変更可です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_MONITORSVRE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_MONITORSVRE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SVRE);
                }
                break;
            case A_OF:
                //******************【追加5月10日】*********************
                // 入力チェックを行います。
                if (upChekInt == 0) {
                    //NULL定数値となる場合エラー
                    if (param == null || "".equals(param)) {
                        if (MHH.isDebug()) {
                            MHH.debug(items + "は必須入力項目です。");
                        }

                        bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                        bo.setDialogMessageId(ERROR_INDISPENSABLE);
                        bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                    }
                    break;
                }
                //*********************************************************
                // 更新前レコードの情報区分と更新後レコードの情報区分がともに監視対象外の場合OKです。
                if (monSt != MONITOR_OFF) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "監視対象外設備相互間のみ変更可です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_MONITORSVRE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_MONITORSVRE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SVRE);
                }
                break;
            default:
                break;
        }
    }

    /**
     * <p>[概 要] int型の項目をチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 対象の名
     * @param fparam 変更前の値
     * @param param 変更後の値（チェック対象）
     * @param cond チェック条件
     * @param bo エラーメッセージを設定するBO
     * @param monSt 監視対象の状態
     * @param upChekInt 更新時の情報区分チェック判断用（upChekInt 0：入力チェック 1: 更新時業務チェック）
     */
    private static void chk(String items, int fparam, int param, int cond,
            int monSt, SComSupportBasicEntryBO bo, int upChekInt) {

        switch (cond) {
            case A_OO:
                // NULL定数値となる場合エラー
                if (param == NullValueConstants.INT_NULL) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "は必須入力項目です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_INDISPENSABLE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                }
                break;
            case A_OX:
                // 特にチェックしません。常にOKです。
                break;
            case A_XX:

                //******************【追加5月10日】*********************
                // 入力チェックを行います。
                if (upChekInt == 0) {
                    //NULL定数値となる場合エラー
                    if (param == NullValueConstants.INT_NULL) {
                        if (MHH.isDebug()) {
                            MHH.debug(items + "は必須入力項目です。");
                        }

                        bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                        bo.setDialogMessageId(ERROR_INDISPENSABLE);
                        bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                    }
                    break;
                }
                //*********************************************************

                // 更新前レコードの値と更新後レコードの値が同じ場合OK、異なる場合NGです。
                if (fparam != param) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "は変更不可です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_SVRE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_SVRE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SVRE);
                }
                break;
            case A_ON:

                //  ****************** 【追加5月10日】*********************
                // 入力チェックを行います。
                if (upChekInt == 0) {
                    //NULL定数値となる場合エラー
                    if (param == NullValueConstants.INT_NULL) {
                        if (MHH.isDebug()) {
                            MHH.debug(items + "は必須入力項目です。");
                        }

                        bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                        bo.setDialogMessageId(ERROR_INDISPENSABLE);
                        bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                    }
                    break;
                }
                //　*********************************************************

                // 更新前レコードの情報区分と更新後レコードの情報区分がともに監視対象の場合OKです。
                if (monSt != MONITOR_ON) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "監視対象設備相互間のみ変更可です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_MONITORSVRE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_MONITORSVRE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SVRE);
                }
                break;
            case A_OF:

                //  ****************** 【追加5月10日】*********************
                // 入力チェックを行います。
                if (upChekInt == 0) {
                    //NULL定数値となる場合エラー
                    if (param == NullValueConstants.INT_NULL) {
                        if (MHH.isDebug()) {
                            MHH.debug(items + "は必須入力項目です。");
                        }

                        bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                        bo.setDialogMessageId(ERROR_INDISPENSABLE);
                        bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                    }
                    break;
                }
                //  *********************************************************

                // 更新前レコードの情報区分と更新後レコードの情報区分がともに監視対象外の場合OKです。
                if (monSt != MONITOR_OFF) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "監視対象外設備相互間のみ変更可です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_MONITORSVRE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_MONITORSVRE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SVRE);
                }
                break;
            default:
                break;
        }
    }

    /**
     * <p>[概 要] long型の項目をチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 対象の名
     * @param fparam 変更前の値
     * @param param 変更後の値（チェック対象）
     * @param cond チェック条件
     * @param bo エラーメッセージを設定するBO
     * @param monSt 監視対象の状態
     * @param upChekInt 更新時の情報区分チェック判断用（upChekInt 0：入力チェック 1: 更新時業務チェック）
     */
    private static void chk(String items, long fparam, long param,
            int cond, int monSt, SComSupportBasicEntryBO bo, int upChekInt) {

        switch (cond) {
            case A_OO:
                // NULL定数値となる場合エラー
                if (param == NullValueConstants.LONG_NULL) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "は必須入力項目です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_INDISPENSABLE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                }
                break;
            case A_OX:
                // 特にチェックしません。常にOKです。
                break;
            case A_XX:
                //****************** 【追加5月10日】*********************
                // 入力チェックを行います。
                if (upChekInt == 0) {
                    //NULL定数値となる場合エラー
                    if (param == NullValueConstants.LONG_NULL) {
                        if (MHH.isDebug()) {
                            MHH.debug(items + "は必須入力項目です。");
                        }

                        bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                        bo.setDialogMessageId(ERROR_INDISPENSABLE);
                        bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                    }
                    break;
                }
                //　*********************************************************
                // 更新前レコードの値と更新後レコードの値が同じ場合OK、異なる場合NGです。
                if (fparam != param) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "は変更不可です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_SVRE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_SVRE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SVRE);
                }
                break;
            case A_ON:
                //****************** 【追加5月10日】*********************
                // 入力チェックを行います。
                if (upChekInt == 0) {
                    //NULL定数値となる場合エラー
                    if (param == NullValueConstants.LONG_NULL) {
                        if (MHH.isDebug()) {
                            MHH.debug(items + "は必須入力項目です。");
                        }

                        bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                        bo.setDialogMessageId(ERROR_INDISPENSABLE);
                        bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                    }
                    break;
                }
                //　*********************************************************
                // 更新前レコードの情報区分と更新後レコードの情報区分がともに監視対象の場合OKです。
                if (monSt != MONITOR_ON) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "監視対象設備相互間のみ変更可です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_MONITORSVRE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_MONITORSVRE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SVRE);
                }
                break;
            case A_OF:
                //****************** 【追加5月10日】*********************
                // 入力チェックを行います。
                if (upChekInt == 0) {
                    //NULL定数値となる場合エラー
                    if (param == NullValueConstants.LONG_NULL) {
                        if (MHH.isDebug()) {
                            MHH.debug(items + "は必須入力項目です。");
                        }

                        bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_INDISPENSABLE, new String[]{items}));
                        bo.setDialogMessageId(ERROR_INDISPENSABLE);
                        bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                    }
                    break;
                }
                //　*********************************************************
                // 更新前レコードの情報区分と更新後レコードの情報区分がともに監視対象外の場合OKです。
                if (monSt != MONITOR_OFF) {
                    if (MHH.isDebug()) {
                        MHH.debug(items + "監視対象外設備相互間のみ変更可です。");
                    }

                    bo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_MONITORSVRE, new String[]{items}));
                    bo.setDialogMessageId(ERROR_MONITORSVRE);
                    bo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SVRE);
                }
                break;
            default:
                break;
        }
    }

    /**
     * <p>[概 要] チェックパターンを決定します。</p>
     * <p>[詳 細] 文字列を連結してチェックパターンマップのキー文字列とし、返却します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBo リクエストＢＯ
     * @return チェックパターンマップのキー
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    private static String patternJudge(SComSupportBasicEntryBO reqBo) throws EscapeBusinessComponentException {

        // チェックパターンマップのキーです。
        // 文字列を連結してチェックパターンマップのキー文字列とします。
        StringBuffer bufPattern = new StringBuffer();

        // 対象テーブル判定
        if (SupportInfoReqSbtCdConstants.INSERT == (reqBo.getReqSbtCd())
                || SupportInfoReqSbtCdConstants.UPDATE == (reqBo.getReqSbtCd())) {
            // アクセス内容の判定
            if (SupportInfoReqSbtCdConstants.INSERT == (reqBo.getReqSbtCd())) {
                bufPattern.append(K_BASIC_TBL + "INS"); // 対応基本テーブルへ登録
            } else if (SupportInfoReqSbtCdConstants.UPDATE == (reqBo.getReqSbtCd())) {
                bufPattern.append(K_BASIC_TBL + "UPD"); // 対応基本テーブルへ更新
            }

            // 情報区分,監視対象状態の判定
            if (JohoKbnCdConstants.BL_MONITOR_ON == reqBo.getJohokbnCd()) {
                bufPattern.append("_BL_MON"); // 情報区分＝BL、（監視対象）
            } else if (JohoKbnCdConstants.BL_MONITOR_OFF == reqBo.getJohokbnCd()) {
                bufPattern.append("_BL_MOFF"); // 情報区分＝  BL、（監視対象外）
            } else if (JohoKbnCdConstants.EXBIZ_MONITOR_ON == reqBo.getJohokbnCd()) {
                bufPattern.append("_EXBIZ_MON"); // 情報区分＝ 業拡、（監視対象）
            } else if (JohoKbnCdConstants.EXBIZ_MONITOR_OFF == reqBo.getJohokbnCd()) {
                bufPattern.append("_EXBIZ_MOFF"); // 情報区分＝業拡、（監視対象外）
            }

            // 情報種別の判定
            if (JohosbtCdConstants.ALARM == reqBo.getJohosbtCd()) {
                bufPattern.append("_ALARM"); // 情報種別＝警報
            } else if (JohosbtCdConstants.DECLARATION == reqBo.getJohosbtCd()) {
                bufPattern.append("_DECLARATION"); // 情報種別＝申告
            } else if (JohosbtCdConstants.INQUIRY == reqBo.getJohosbtCd()) {
                bufPattern.append("_INQUIRY"); // 情報種別＝問合せ
            } else if (JohosbtCdConstants.WORK_DISCOVERY == reqBo.getJohosbtCd()) {
                bufPattern.append("_WORKDISC"); // 情報種別＝作業発見
            }

            // 情報種別が警報のとき、呼び出し元を設定する。
            if (JohosbtCdConstants.ALARM == reqBo.getJohosbtCd()) {
                // 呼び出し元の判定
                if (SComSupportBasicEntryBO.CALL_ORIGIN_SYSTEM == reqBo.getCallOrigin()) {
                    bufPattern.append("_SYS"); // システム自動発行
                } else if (SComSupportBasicEntryBO.CALL_ORIGIN_EVENT == reqBo.getCallOrigin()) {
                    bufPattern.append("_KEIHOEVENT"); // 警報画面、イベント履歴から選択
                } else if (SComSupportBasicEntryBO.CALL_ORIGIN_INDIVIDUAL == reqBo.getCallOrigin()) {
                    bufPattern.append("_CLIENT"); // 個別入力
                }
            }

        } else if (SupportInfoReqSbtCdConstants.INSERT_R == (reqBo.getReqSbtCd())
                || SupportInfoReqSbtCdConstants.UPDATE_R == (reqBo.getReqSbtCd())) {
            // アクセス内容の判定
            if (SupportInfoReqSbtCdConstants.INSERT_R == (reqBo.getReqSbtCd())) {
                bufPattern.append(K_RIREKI_TBL + "INS"); // 対応履歴テーブルへ登録
            } else if (SupportInfoReqSbtCdConstants.UPDATE_R == (reqBo.getReqSbtCd())) {
                bufPattern.append(K_RIREKI_TBL + "UPD"); // 対応履歴テーブルへ更新
            }

            // 手入力(対応履歴画面から呼びだされた)か、それ以外かの判定
            if (reqBo.getCallOrigin() == SComSupportBasicEntryBO.CALL_ORIGIN_SYSTEM) {
                bufPattern.append("_HANDELSE"); // 手入力以外
            } else {
                bufPattern.append("_HAND"); // 手入力(対応履歴画面から呼びだされた)
            }

            // 対応区分ＣＤの判定
            switch (reqBo.getTaiouKbn()) {
                case TaiouKbnConstants.ALARM_GEN:
                    bufPattern.append("_ALARMGEN"); // 警報発生
                    break;
                case TaiouKbnConstants.ALARM_REST:
                    bufPattern.append("_ALARMREST"); // 警報復旧
                    break;
                case TaiouKbnConstants.ALARM_CONFIRM:
                    bufPattern.append("_ALARMCONFIRM"); // 警報確認
                    break;
                case TaiouKbnConstants.INFO_PUBLISH:
                    // 呼び出し元がシステム自動発行のとき「情報配信（自動）」それ以外のとき「情報配信」
                    if (SComSupportBasicEntryBO.CALL_ORIGIN_SYSTEM == reqBo.getCallOrigin()) {
                        bufPattern.append("_ALARMCONFIRM"); // 情報配信（自動）
                    } else {
                        bufPattern.append("_INFOPUBLISH"); // 情報配信
                    }
                    break;
                case TaiouKbnConstants.ZEROHOU_CONTACT:
                    bufPattern.append("_ZEROREN"); // ０報連絡
                    break;
                case TaiouKbnConstants.REN_END_CONTACT:
                    bufPattern.append("_ENDREN"); // 終報連絡
                    break;
                case TaiouKbnConstants.CUSTOMER_SRCH:
                    bufPattern.append("_CSTREN"); // お客様連絡
                    break;
                case TaiouKbnConstants.INFO_CONTACT:
                    bufPattern.append("_INFOREN"); // 情報連絡
                    break;
                case TaiouKbnConstants.KAKETUKE_RE:
                    bufPattern.append("_RUNREQ"); // 駆付け要請
                    break;
                case TaiouKbnConstants.REN_DEN:
                    bufPattern.append("_DENREN"); // 電力会社連絡
                    break;
                case TaiouKbnConstants.MAKERREN:
                    bufPattern.append("_MREN"); // メーカ連絡
                    break;
                case TaiouKbnConstants.KAKETUKE:
                    bufPattern.append("_RUN"); // 駆付け
                    break;
                case TaiouKbnConstants.ENTER:
                    bufPattern.append("_ENTER"); // 入局
                    break;
                case TaiouKbnConstants.EXIT:
                    bufPattern.append("_EXIT"); // 退局
                    break;
                case TaiouKbnConstants.SYUURI:
                    bufPattern.append("_SYURI"); // 修理・措置
                    break;
                case TaiouKbnConstants.TEMP_RECOVERY:
                    bufPattern.append("_RECOVERYT"); // 仮回復
                    break;
                case TaiouKbnConstants.RECOVERY:
                    bufPattern.append("_RECOVERY"); // 本回復
                    break;
                case TaiouKbnConstants.EKNSA:
                    bufPattern.append("_FINI"); // 最終検査
                    break;
                case TaiouKbnConstants.REQ:
                    bufPattern.append("_INQUIRY"); // 問合わせ
                    break;
                case TaiouKbnConstants.DECLARATION:
                    bufPattern.append("_DECLARATION"); // 申告
                    break;
                case TaiouKbnConstants.WORK_DISCOVERY:
                    bufPattern.append("_WORKDISC"); // 作業発見
                    break;
                case TaiouKbnConstants.ELSE:
                    bufPattern.append("_ELSE"); // その他
                    break;
                default:
                    break;
            }

        } else {

            if (MHH.isDebug()) {
                MHH.debug("■不正な要求種別コードが指定されています。");
            }
            throw new EscapeBusinessComponentException();

        }

        if (MHH.isDebug()) {
            MHH.debug("■チェックパターンマップのキー=" + bufPattern.toString());
        }

        return bufPattern.toString();
    }

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SComSupportBasicInputJudge.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
