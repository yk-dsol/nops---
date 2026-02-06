package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;


/**
 * <p>[概 要] 定間隔計測表示応答電文抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/20 v3_2-35 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2007/11/20 原口 雅則 v3_2-35 変更
 */
public abstract class AbstractRegIntMeasDispReqMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractRegIntMeasDispReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 定間隔計測表示電文ＩＤです。
     */
    public static final String MESSAGE_ID = "BC0101";

    /**
     * 定間隔計測表示デシジョンポイント１の分岐タイプ（画面初期表示処理（メニュー起動））です。
     * 定間隔計測表示デシジョンポイント１での分岐でプロセッサ１の処理へ分岐します。
     */
    public static final int DESISION_TYPE_P_1 = 1;

    /**
     * 定間隔計測表示デシジョンポイント１の分岐タイプ（画面初期表示処理（他画面起動））です。
     * 定間隔計測表示デシジョンポイント１での分岐でプロセッサ２の処理へ分岐します。
     */
    public static final int DESISION_TYPE_P_2 = 2;

    /**
     * 定間隔計測表示デシジョンポイント１の分岐タイプ（検索ボタン（ビル）押下処理）です。
     * 定間隔計測表示デシジョンポイント１での分岐でプロセッサ３の処理へ分岐します。
     */
    public static final int DESISION_TYPE_P_3 = 3;

//    /**
//     * 定間隔計測表示デシジョンポイント１の分岐タイプ（検索ボタン（バーコード番号）押下処理１）です。
//     * 定間隔計測表示デシジョンポイント１での分岐でプロセッサ４の処理へ分岐します。
//     */
//    public static final int DESISION_TYPE_P_4 = 4;

    /**
     * 定間隔計測表示デシジョンポイント１の分岐タイプ（検索ボタン（バーコード番号）押下処理２）です。
     * 定間隔計測表示デシジョンポイント１での分岐でプロセッサ５の処理へ分岐します。
     */
    public static final int DESISION_TYPE_P_5 = 5;

    /**
     * 定間隔計測表示デシジョンポイント１の分岐タイプ（実行ボタン押下処理）です。
     * 定間隔計測表示デシジョンポイント１での分岐でプロセッサ６の処理へ分岐します。
     */
    public static final int DESISION_TYPE_P_6 = 6;

    /**
     * 定間隔計測表示デシジョンポイント１の分岐タイプ（定間隔計測再表示処理）です。
     * 定間隔計測表示デシジョンポイント１での分岐でプロセッサ７の処理へ分岐します。
     */
    public static final int DESISION_TYPE_P_7 = 7;

    /**
     * 定間隔計測表示デシジョンポイント１の分岐タイプ（一時記録ボタン押下処理）です。
     * 定間隔計測表示デシジョンポイント１での分岐でプロセッサ８の処理へ分岐します。
     */
    public static final int DESISION_TYPE_P_8 = 8;

    /**
     * 定間隔計測表示デシジョンポイント１の分岐タイプ（画面終了処理）です。
     * 定間隔計測表示デシジョンポイント１での分岐でプロセッサ９の処理へ分岐します。
     */
    public static final int DESISION_TYPE_P_9 = 9;

    // v3_2-35 追加開始
    /**
     * 定間隔計測表示デシジョンポイント１の分岐タイプ（計測情報取得処理）です。
     * 定間隔計測表示デシジョンポイント１での分岐でプロセッサ１１の処理へ分岐します。
     */
    public static final int DESISION_TYPE_P_11 = 11;
    // v3_2-35 追加終了

    /**
     * 定間隔計測表示デシジョンポイント１の分岐タイプです。
     */
    private int desisionType;


    /**
     * <p>[概 要] 定間隔計測表示応答電文のインスタンスを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測表示応答電文
     */
    public abstract AbstractRegIntMeasDispReplyMsgBO getResponseMessage();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] Ｃ／Ｓ間電文定間隔計測表示パッケージより外部からの継承を禁止します。</p>
     */
    AbstractRegIntMeasDispReqMsgBO() {

    }


    /**
     * <p>[概 要] 定間隔計測表示デシジョンポイント１の分岐タイプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測表示デシジョンポイント１の分岐タイプ
     */
    public int getDesisionType() {

        return desisionType;
    }


    /**
     * <p>[概 要] 定間隔計測表示デシジョンポイント１の分岐タイプを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDesisionType 定間隔計測表示デシジョンポイント１の分岐タイプ
     */
    public void setDesisionType(int newDesisionType) {

        this.desisionType = newDesisionType;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        // デシジョンタイプ
        sb.append(", desisionType = ");
        sb.append(desisionType);
        return sb.toString();
    }



    /**
     * <p>[概 要] オブジェクトの配列の文字列表現を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param valuename オブジェクトの配列名
     * @param obj オブジェクトの配列
     * @return オブジェクトの配列の文字列表現
     */
    protected static String arrayToString(String valuename, Object[] obj) {

        StringBuffer sb = new StringBuffer();
        sb.append(", ");
        sb.append(valuename);
        sb.append(" = ");
        if (obj != null) {
            sb.append("{");
            for (int i = 0; i < obj.length; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = {");
                sb.append(obj[i]);
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(obj);
        }
        return sb.toString();
    }


    /**
     * <p>[概 要] int 配列の文字列表現を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param valuename int 配列名
     * @param intarray int 配列
     * @return int 配列の文字列表現
     */
    protected static String arrayToString(String valuename, int[] intarray) {

        StringBuffer sb = new StringBuffer();
        sb.append(", ");
        sb.append(valuename);
        sb.append(" = ");
        if (intarray != null) {
            sb.append("{");
            for (int i = 0; i < intarray.length; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(intarray[i]);
            }
            sb.append("}");
        } else {
            sb.append(intarray);
        }
        return sb.toString();
    }


    /**
     * <p>[概 要] java.lang.String 配列の文字列表現を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param valuename int 配列名
     * @param array java.lang.String 配列
     * @return int 配列の文字列表現
     */
    protected static String arrayToString(String valuename, String[] array) {

        StringBuffer sb = new StringBuffer();
        sb.append(", ");
        sb.append(valuename);
        sb.append(" = ");
        if (array != null) {
            sb.append("{");
            for (int i = 0; i < array.length; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(array[i]);
            }
            sb.append("}");
        } else {
            sb.append(array);
        }
        return sb.toString();
    }
}

/*
 * $Log: AbstractRegIntMeasDispReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */