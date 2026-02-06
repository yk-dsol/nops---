package jp.co.ntt_f.ops.common.bizcomponent.relatefile;

import java.io.InputStream;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 関連ファイル登録を行うインサートビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 */
public class SComSupportAppendEntryInsertBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportAppendEntryInsertBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 連絡情報配信履歴IDです。
     */
    private String renrakuJyouhouHaisinRID = null;

    /**
     * 対応履歴ID格納変数です。
     */
    private String taiouRID = null;

    /**
     * ファイル名称格納リスト変数です。
     */
    private String fileName = null;

    /**
     * ファイル実体格納リスト変数です。
     */
    private InputStream file = null;

    /**
     * ファイルの長さ格納変数です。
     */
    private int fileLength = 0;

    /**
     * 更新者IDです。
     */
    private String userID = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComSupportAppendEntryInsertBO() {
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
     * <p>[概 要] 対応履歴履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴ID
     */
    public String getTaiouRID() {
        return this.taiouRID;
    }

    /**
     * <p>[概 要] 対応履歴履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouRID 対応履歴ID
     */
    public void setTaiouRID(String newTaiouRID) {
        this.taiouRID = newTaiouRID;
    }

    /**
     * <p>[概 要] ファイル名称格納を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル名称格納
     */
    public String getFileName() {
        return this.fileName;
    }

    /**
     * <p>[概 要] ファイル名称格納を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFileName ファイル名称格納
     */
    public void setFileName(String newFileName) {
        this.fileName = newFileName;
    }

    /**
     * <p>[概 要] ファイルInputStreamを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイルInputStream
     */
    public InputStream getFile() {
        return this.file;
    }

    /**
     * <p>[概 要] ファイルInputStreamを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFile ファイルInputStream
     */
    public void setFile(InputStream newFile) {
        this.file = newFile;
    }

    /**
     * <p>[概 要] ファイルの長さを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイルの長さ
     */
    public int getFileLength() {
        return this.fileLength;
    }

    /**
     * <p>[概 要] ファイルの長さを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFileLength ファイルの長さ
     */
    public void setFileLength(int newFileLength) {
        this.fileLength = newFileLength;
    }

    /**
     * <p>[概 要] 更新者IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新者ID
     */
    public String getUserID() {
        return this.userID;
    }

    /**
     * <p>[概 要] 更新者IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserID 更新者ID
     */
    public void setUserID(String newUserID) {
        this.userID = newUserID;
    }
}

/*
 * $Log: SComSupportAppendEntryInsertBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
