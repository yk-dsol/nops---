package jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態情報表示要求電文の抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public abstract class AbstractOpeStatInfoDispRequestMsgBO extends AbstractCsMessage
                implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractOpeStatInfoDispRequestMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 運転状態情報表示電文ＩＤです。
     */
    public static final String MESSAGE_ID = "BC0501";

    /**
     * 振分情報(画面初期表示処理)です。
     */
    public static final String DESISION_TYPE_P_1 = "画面初期表示";

    /**
     * 振分情報(運転状態情報項目変更処理)です。
     */
    public static final String DESISION_TYPE_P_2 = "運転状態情報項目変更";

    /**
     * 振分情報(運転状態情報再表示処理)です。
     */
    public static final String DESISION_TYPE_P_3 = "運転状態情報再表示";

    /**
     * 振分情報(画面終了処理)です。
     */
    public static final String DESISION_TYPE_P_4 = "画面終了";

    /**
     * 振分情報です。
     */
    private String desisionType;


    /**
     * <p>[概 要] 振分情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 振分情報
     */
    public String getDesisionType() {

        return desisionType;
    }


    /**
     * <p>[概 要] 振分情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDesisionType 振分情報
     */
    public void setDesisionType(String newDesisionType) {

        this.desisionType = newDesisionType;
    }


    /**
     * <p>[概 要] 応答電文のインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 応答電文
     */
    public abstract AbstractOpeStatInfoDispResponseMsgBO getResponseMessage();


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

}


/*
 * $Log: AbstractOpeStatInfoDispRequestMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */