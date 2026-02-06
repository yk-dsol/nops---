
package jp.co.ntt_f.ops.operation.common.constants;

/**
 * <p>[概 要] 警報マスク設定通知電文の更新種別の定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
public final class AlarmMaskUpdKindConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskUpdKindConstants.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] privateです。他から生成できません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private AlarmMaskUpdKindConstants() {
    }

    /**
     * 追加。
     */
    public static final int ADD = 1;

    /**
     * 更新。
     */
    public static final int UPDATE = 2;

    /**
     * 削除。
     */
    public static final int DELETE = 3;

}

/*
 * $Log: AlarmMaskUpdKindConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
