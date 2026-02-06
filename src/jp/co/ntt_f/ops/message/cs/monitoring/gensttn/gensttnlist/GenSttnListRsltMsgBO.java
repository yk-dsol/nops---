package jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 発生状況一覧結果電文クラスです。</p>
 * <p>[詳 細] 発生状況一覧の結果のためのＣＳ電文クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 */
public class GenSttnListRsltMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListRsltMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ブロック支店リストです。
     */
    private ArrayList arrayBlockList = null;

    /**
     * 県域支店リストです。
     */
    private ArrayList arrayKenikiList = null;

    /**
     * サービスセンタリストです。
     */
    private ArrayList arrayScList = null;

    /**
     * ビルリストです。
     */
    private ArrayList arrayBilList = null;

    /**
     * ビル資産管理会社リストです。
     */
    private ArrayList arrayBilAsstList = null;

    /**
     * 設備資産管理会社リストです。
     */
    private ArrayList arrayEquipAsstList = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GenSttnListRsltMsgBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public GenSttnListRsltMsgBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] ビル資産管理会社リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社リスト
     */
    public ArrayList getArrayBilAsstList() {
        return arrayBilAsstList;
    }

    /**
     * <p>[概 要] ビル資産管理会社リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newArrayBilAsstList ビル資産管理会社リスト
     */
    public void setArrayBilAsstList(ArrayList newArrayBilAsstList) {
        arrayBilAsstList = newArrayBilAsstList;
    }

    /**
     * <p>[概 要] ビルリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルリスト
     */
    public ArrayList getArrayBilList() {
        return arrayBilList;
    }

    /**
     * <p>[概 要] ビルリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newArrayBilList ビルリスト
     */
    public void setArrayBilList(ArrayList newArrayBilList) {
        arrayBilList = newArrayBilList;
    }

    /**
     * <p>[概 要] ブロック支店リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店リスト
     */
    public ArrayList getArrayBlockList() {
        return arrayBlockList;
    }

    /**
     * <p>[概 要] ブロック支店リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newArrayBlockList ブロック支店リスト
     */
    public void setArrayBlockList(ArrayList newArrayBlockList) {
        arrayBlockList = newArrayBlockList;
    }

    /**
     * <p>[概 要] 設備資産管理会社リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社リスト
     */
    public ArrayList getArrayEquipAsstList() {
        return arrayEquipAsstList;
    }

    /**
     * <p>[概 要] 設備資産管理会社リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newArrayEquipAsstList 設備資産管理会社リスト
     */
    public void setArrayEquipAsstList(ArrayList newArrayEquipAsstList) {
        arrayEquipAsstList = newArrayEquipAsstList;
    }

    /**
     * <p>[概 要] 県域支店リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店リスト
     */
    public ArrayList getArrayKenikiList() {
        return arrayKenikiList;
    }

    /**
     * <p>[概 要] 県域支店リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newArrayKenikiList 県域支店リスト
     */
    public void setArrayKenikiList(ArrayList newArrayKenikiList) {
        arrayKenikiList = newArrayKenikiList;
    }

    /**
     * <p>[概 要] サービスセンタリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタリスト
     */
    public ArrayList getArrayScList() {
        return arrayScList;
    }

    /**
     * <p>[概 要] サービスセンタリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newArrayScList サービスセンタリスト
     */
    public void setArrayScList(ArrayList newArrayScList) {
        arrayScList = newArrayScList;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", arrayBlockList = {");
        int blockListSize = (arrayBlockList == null ? 0 : arrayBlockList.size());
        for (int i = 0; i < blockListSize; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(arrayBlockList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        sb.append(", arrayKenikiList = {");
        int kenikiListSize = (arrayKenikiList == null ? 0 : arrayKenikiList.size());
        for (int i = 0; i < kenikiListSize; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(arrayKenikiList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        sb.append(", arrayScList = {");
        int scListSize = (arrayScList == null ? 0 : arrayScList.size());
        for (int i = 0; i < scListSize; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(arrayScList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        sb.append(", arrayBilAsstList = {");
        int bilAsstListSize = (arrayBilAsstList == null ? 0 : arrayBilAsstList.size());
        for (int i = 0; i < bilAsstListSize; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(arrayBilAsstList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        sb.append(", arrayBilList = {");
        int bilListSize = (arrayBilList == null ? 0 : arrayBilList.size());
        for (int i = 0; i < bilListSize; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(arrayBilList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        sb.append(", arrayEquipAsstList = {");
        int equipAsstListSize = (arrayEquipAsstList == null ? 0 : arrayEquipAsstList.size());
        for (int i = 0; i < equipAsstListSize; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(arrayEquipAsstList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: GenSttnListRsltMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */