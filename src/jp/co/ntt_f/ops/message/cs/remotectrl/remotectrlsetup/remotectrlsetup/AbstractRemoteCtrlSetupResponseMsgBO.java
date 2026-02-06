package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 遠隔制御設定応答電文の抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public abstract class AbstractRemoteCtrlSetupResponseMsgBO extends
                AbstractCsMessage implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractRemoteCtrlSetupResponseMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public AbstractRemoteCtrlSetupResponseMsgBO(
                    AbstractRemoteCtrlSetupRequestMsgBO requestMessage) {

        super(requestMessage);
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
     * <p>[概 要] long 配列の文字列表現を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param valuename int 配列名
     * @param array long 配列
     * @return int 配列の文字列表現
     */
    protected static String arrayToString(String valuename, long[] array) {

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
 * $Log: AbstractRemoteCtrlSetupResponseMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */