package jp.co.ntt_f.ops.client.common.util.misc;

import java.io.IOException;

import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;

/**
 * <p>[概 要] 指定されたURLをブラウザに表示します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 安田 貴彦
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public final class HtmlUtil {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HtmlUtil.java,v 1.2 2017/06/20 04:33:09 h-koike Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private HtmlUtil() {
    }

    /**
     * <p>[概 要] 指定されたURLでブラウザを起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param urlName URL
     * @exception IOException ファイルのI/Oエラーが発生した場合
     */
    public static void showie(String urlName)
    throws IOException {

        String iename = new String(ClientCommonPathConstants.IE_FILE_PATH);

        //III-V1-4 対応 変更開始
        //Runtime.getRuntime().exec(new String[ ] {iename, urlName});
        Process process = null;
        try{
            process = Runtime.getRuntime().exec(new String[ ] {iename, urlName});
        } catch (IOException e) {
        } finally {
            if(process != null){
                if(process.getErrorStream() != null){
                    process.getErrorStream().close();
                }
                if(process.getInputStream() != null){
                    process.getInputStream().close();
                }
                if(process.getOutputStream() != null){
                    process.getOutputStream().close();
                }
            }
        }
        //III-V1-4 対応 変更終了

    }

}

/*
 * $Log: HtmlUtil.java,v $
 * Revision 1.2  2017/06/20 04:33:09  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */
