package jp.co.ntt_f.ops.common.bizcomponent.relatefile;

import java.util.ArrayList;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 関連ファイルテーブル登録時のリクエストBOです。</p>
 * <p>[詳 細] 検索条件を保持します。
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/16 CWK2-0145 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 * @author 2006/05/16 辻本 雅章 CWK2-0145 SI4 故障対応
 */
public class SComSupportAppendEntryBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportAppendEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応履歴ID格納変数です。
     */
    private String taiouRID = null;

    /**
     * 連絡情報配信履歴IDです。
     */
    private String renrakuJyouhouHaisinRID = null;

    /**
     * ファイル名称格納リスト変数です。
     */
    // CWK2-0145 SI4 修正開始
//    private ArrayList fileName = new ArrayList();
    private String[] fileName = new String[0];
    // CWK2-0145 SI4 修正終了

    /**
     * ファイル実体格納リスト変数です。
     * Dimension 0 : ファイルの配列
     * Dimension 1 : ファイル実体
     */
    // CWK2-0145 SI4 修正開始
//    private HashMap file = new HashMap();
    private byte[][] file = new byte[0][0];
    // CWK2-0145 SI4 修正終了

    /**
     * ファイルの長さ格納変数です。
     */
    private int[] fileLength;

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public SComSupportAppendEntryBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComSupportAppendEntryBO() {
        super();
    }

    /**
     * <p>[概 要] 対応履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴ID
     */
    public String getTaiouRID() {
        return this.taiouRID;
    }

    /**
     * <p>[概 要] 対応履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouRID 対応履歴ID
     */
    public void setTaiouRID(Long newTaiouRID) {
        this.taiouRID = String.valueOf(newTaiouRID);
    }

    /**
     * <p>[概 要] 連絡情報配信履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡情報配信履歴ID
     */
    public String getRenrakuJyouhouHaisinRID() {
        return this.renrakuJyouhouHaisinRID;
    }

    /**
     * <p>[概 要] 連絡情報配信履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuJyouhouHaisinRID 連絡情報配信履歴ID
     */
    public void setRenrakuJyouhouHaisinRID(String newRenrakuJyouhouHaisinRID) {
        this.renrakuJyouhouHaisinRID = newRenrakuJyouhouHaisinRID;
    }

    /**
     * <p>[概 要] ファイル名称格納リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル名称格納リスト
     */
    // CWK2-0145 SI4 修正開始
//    public ArrayList getFileName() {
    public String[] getFileName() {
    // CWK2-0145 SI4 修正終了
        return this.fileName;
    }

    /**
     * <p>[概 要] ファイル名称格納リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFileName ファイル名称格納リスト
     */
    // CWK2-0145 SI4 修正開始
//    public void setFileName(ArrayList newFileName) {
    public void setFileName(String[] newFileName) {
    // CWK2-0145 SI4 修正終了
        this.fileName = newFileName;
    }

    /**
     * <p>[概 要] ファイル格納HashMapを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイルHashMap
     */
    // CWK2-0145 SI4 修正開始
//    public HashMap getFile() {
    public byte[][] getFile() {
    // CWK2-0145 SI4 修正終了
        return this.file;
    }

    /**
     * <p>[概 要] ファイル格納HashMapを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFile ファイル格納HashMap
     */
    // CWK2-0145 SI4 修正開始
//    public void setFile(HashMap newFile) {
    public void setFile(byte[][] newFile) {
    // CWK2-0145 SI4 修正終了
        this.file = newFile;
    }

    /**
     * <p>[概 要] ファイルの長さを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイルの長さ
     */
    public int[] getFileLength() {
        return this.fileLength;
    }

    /**
     * <p>[概 要] ファイルの長さを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFileLength ファイルの長さ
     */
    public void setFileLength(int[] newFileLength) {
        this.fileLength = newFileLength;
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
        sb.append(", taiouRID = ");
        sb.append(taiouRID);
        sb.append(", renrakuJyouhouHaisinRID = ");
        sb.append(renrakuJyouhouHaisinRID);
        sb.append(", fileName = ");
        sb.append(fileName);
        sb.append(", file = ");
        sb.append(file);
        sb.append(", fileLength = ");
        sb.append(fileLength);

        return sb.toString();

    }
}

/*
 * $Log: SComSupportAppendEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
